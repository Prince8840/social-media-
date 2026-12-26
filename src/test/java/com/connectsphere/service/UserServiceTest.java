package com.connectsphere.service;

import com.connectsphere.dto.RegisterRequestDto;
import com.connectsphere.dto.UserProfileDto;
import com.connectsphere.entity.Role;
import com.connectsphere.entity.User;
import com.connectsphere.enums.RoleType;
import com.connectsphere.exception.BadRequestException;
import com.connectsphere.mapper.UserMapper;
import com.connectsphere.repository.FollowerRepository;
import com.connectsphere.repository.PostRepository;
import com.connectsphere.repository.RoleRepository;
import com.connectsphere.repository.UserRepository;
import com.connectsphere.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private FollowerRepository followerRepository;

    @Mock
    private PostRepository postRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private UserMapper userMapper;

    @Mock
    private MediaStorageService mediaStorageService;

    @InjectMocks
    private UserServiceImpl userService;

    private RegisterRequestDto registerDto;
    private User testUser;
    private Role userRole;

    @BeforeEach
    void setUp() {
        userRole = Role.builder().id(1L).name(RoleType.ROLE_USER).build();

        registerDto = RegisterRequestDto.builder()
                .username("testuser")
                .email("test@connectsphere.com")
                .password("Password123!")
                .confirmPassword("Password123!")
                .firstName("Test")
                .lastName("User")
                .build();

        testUser = User.builder()
                .id(1L)
                .username("testuser")
                .email("test@connectsphere.com")
                .password("hashed_password")
                .firstName("Test")
                .lastName("User")
                .roles(Set.of(userRole))
                .enabled(true)
                .build();
    }

    @Test
    @DisplayName("Should successfully register a new user")
    void registerUser_Success() {
        when(userRepository.existsByUsername(anyString())).thenReturn(false);
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(roleRepository.findByName(RoleType.ROLE_USER)).thenReturn(Optional.of(userRole));
        when(passwordEncoder.encode(anyString())).thenReturn("hashed_password");
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        User result = userService.registerUser(registerDto);

        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    @DisplayName("Should throw Exception when passwords mismatch during registration")
    void registerUser_PasswordMismatch_ThrowsException() {
        registerDto.setConfirmPassword("DifferentPassword");

        assertThrows(BadRequestException.class, () -> userService.registerUser(registerDto));
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    @DisplayName("Should retrieve user profile DTO")
    void getUserProfile_Success() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(followerRepository.countByFollowing(testUser)).thenReturn(10L);
        when(followerRepository.countByFollower(testUser)).thenReturn(5L);
        when(postRepository.countByAuthor(testUser)).thenReturn(2L);

        UserProfileDto dto = UserProfileDto.builder()
                .id(1L)
                .username("testuser")
                .followersCount(10L)
                .followingCount(5L)
                .postsCount(2L)
                .build();

        when(userMapper.toProfileDto(eq(testUser), eq(10L), eq(5L), eq(2L), anyBoolean(), anyBoolean())).thenReturn(dto);

        UserProfileDto result = userService.getUserProfile("testuser", "testuser");

        assertNotNull(result);
        assertEquals(10L, result.getFollowersCount());
    }
}
