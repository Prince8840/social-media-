package com.connectsphere.service.impl;

import com.connectsphere.dto.*;
import com.connectsphere.entity.Role;
import com.connectsphere.entity.User;
import com.connectsphere.enums.RoleType;
import com.connectsphere.exception.BadRequestException;
import com.connectsphere.exception.ResourceNotFoundException;
import com.connectsphere.mapper.UserMapper;
import com.connectsphere.repository.*;
import com.connectsphere.service.MediaStorageService;
import com.connectsphere.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final FollowerRepository followerRepository;
    private final PostRepository postRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final MediaStorageService mediaStorageService;

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, FollowerRepository followerRepository, PostRepository postRepository, PasswordEncoder passwordEncoder, UserMapper userMapper, MediaStorageService mediaStorageService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.followerRepository = followerRepository;
        this.postRepository = postRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
        this.mediaStorageService = mediaStorageService;
    }

    @Override
    @Transactional
    public User registerUser(RegisterRequestDto registerDto) {
        if (!registerDto.getPassword().equals(registerDto.getConfirmPassword())) {
            throw new BadRequestException("Passwords do not match");
        }
        if (userRepository.existsByUsername(registerDto.getUsername())) {
            throw new BadRequestException("Username is already taken");
        }
        if (userRepository.existsByEmail(registerDto.getEmail())) {
            throw new BadRequestException("Email is already registered");
        }

        Role userRole = roleRepository.findByName(RoleType.ROLE_USER)
                .orElseGet(() -> roleRepository.save(Role.builder().name(RoleType.ROLE_USER).build()));

        User user = User.builder()
                .username(registerDto.getUsername().toLowerCase().trim())
                .email(registerDto.getEmail().toLowerCase().trim())
                .password(passwordEncoder.encode(registerDto.getPassword()))
                .firstName(registerDto.getFirstName().trim())
                .lastName(registerDto.getLastName().trim())
                .roles(new HashSet<>(Collections.singletonList(userRole)))
                .enabled(true)
                .accountNonLocked(true)
                .emailVerified(false)
                .build();

        log.info("Registering new user: {}", user.getUsername());
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
    }

    @Override
    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
    }

    @Override
    @Transactional(readOnly = true)
    public UserProfileDto getUserProfile(String username, String currentUsername) {
        User user = findByUsername(username);
        User currentUser = currentUsername != null ? userRepository.findByUsername(currentUsername).orElse(null) : null;

        long followersCount = followerRepository.countByFollowing(user);
        long followingCount = followerRepository.countByFollower(user);
        long postsCount = postRepository.countByAuthor(user);

        boolean isFollowing = currentUser != null && followerRepository.existsByFollowerAndFollowing(currentUser, user);
        boolean isOwnProfile = currentUser != null && currentUser.getId().equals(user.getId());

        return userMapper.toProfileDto(user, followersCount, followingCount, postsCount, isFollowing, isOwnProfile);
    }

    @Override
    @Transactional
    public UserProfileDto updateProfile(String username, ProfileEditDto editDto) {
        User user = findByUsername(username);

        user.setFirstName(editDto.getFirstName());
        user.setLastName(editDto.getLastName());
        user.setBio(editDto.getBio());

        if (editDto.getProfileImage() != null && !editDto.getProfileImage().isEmpty()) {
            String profilePicUrl = mediaStorageService.storeFile(editDto.getProfileImage(), user);
            user.setProfilePictureUrl(profilePicUrl);
        }

        if (editDto.getCoverImage() != null && !editDto.getCoverImage().isEmpty()) {
            String coverUrl = mediaStorageService.storeFile(editDto.getCoverImage(), user);
            user.setCoverPhotoUrl(coverUrl);
        }

        User updatedUser = userRepository.save(user);
        log.info("Profile updated for user: {}", username);
        return getUserProfile(updatedUser.getUsername(), username);
    }

    @Override
    @Transactional
    public void changePassword(String username, PasswordChangeDto passwordDto) {
        User user = findByUsername(username);

        if (!passwordEncoder.matches(passwordDto.getCurrentPassword(), user.getPassword())) {
            throw new BadRequestException("Current password is incorrect");
        }
        if (!passwordDto.getNewPassword().equals(passwordDto.getConfirmNewPassword())) {
            throw new BadRequestException("New passwords do not match");
        }

        user.setPassword(passwordEncoder.encode(passwordDto.getNewPassword()));
        userRepository.save(user);
        log.info("Password changed successfully for user: {}", username);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserProfileDto> searchUsers(String query, String currentUsername, Pageable pageable) {
        Page<User> users = userRepository.searchUsers(query, pageable);
        return users.map(user -> getUserProfile(user.getUsername(), currentUsername));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserProfileDto> getAllUsersExcept(String currentUsername) {
        return userRepository.findByUsernameNot(currentUsername).stream()
                .map(user -> getUserProfile(user.getUsername(), currentUsername))
                .toList();
    }
}
