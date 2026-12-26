package com.connectsphere.controller;

import com.connectsphere.constants.AppConstants;
import com.connectsphere.dto.PasswordChangeDto;
import com.connectsphere.dto.PostResponseDto;
import com.connectsphere.dto.ProfileEditDto;
import com.connectsphere.dto.UserProfileDto;
import com.connectsphere.exception.BadRequestException;
import com.connectsphere.service.*;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    private static final Logger log = LoggerFactory.getLogger(ProfileController.class);

    private final UserService userService;
    private final PostService postService;
    private final FollowService followService;
    private final NotificationService notificationService;
    private final MessageService messageService;

    public ProfileController(UserService userService, PostService postService, FollowService followService, NotificationService notificationService, MessageService messageService) {
        this.userService = userService;
        this.postService = postService;
        this.followService = followService;
        this.notificationService = notificationService;
        this.messageService = messageService;
    }

    @GetMapping("/{username}")
    public String viewProfile(@PathVariable("username") String username,
                              @RequestParam(value = "page", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
                              @AuthenticationPrincipal UserDetails userDetails,
                              Model model) {
        String currentUsername = userDetails.getUsername();
        UserProfileDto profileDto = userService.getUserProfile(username, currentUsername);

        Pageable pageable = PageRequest.of(page, 10, Sort.by("createdAt").descending());
        Page<PostResponseDto> userPosts = postService.getUserPosts(username, currentUsername, pageable);

        model.addAttribute("profile", profileDto);
        model.addAttribute("userPosts", userPosts);
        model.addAttribute("currentUser", userService.getUserProfile(currentUsername, currentUsername));
        model.addAttribute("unreadNotificationCount", notificationService.getUnreadNotificationCount(currentUsername));
        model.addAttribute("unreadMessageCount", messageService.getUnreadMessageCount(currentUsername));

        return "profile/view";
    }

    @GetMapping("/edit")
    public String showEditProfileForm(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        String currentUsername = userDetails.getUsername();
        UserProfileDto profile = userService.getUserProfile(currentUsername, currentUsername);

        ProfileEditDto editDto = ProfileEditDto.builder()
                .firstName(profile.getFirstName())
                .lastName(profile.getLastName())
                .bio(profile.getBio())
                .build();

        model.addAttribute("profileEditDto", editDto);
        model.addAttribute("profile", profile);
        model.addAttribute("passwordChangeDto", new PasswordChangeDto());
        return "profile/edit";
    }

    @PostMapping("/edit")
    public String updateProfile(@Valid @ModelAttribute("profileEditDto") ProfileEditDto editDto,
                                BindingResult bindingResult,
                                @AuthenticationPrincipal UserDetails userDetails,
                                RedirectAttributes redirectAttributes,
                                Model model) {
        String currentUsername = userDetails.getUsername();
        if (bindingResult.hasErrors()) {
            model.addAttribute("profile", userService.getUserProfile(currentUsername, currentUsername));
            model.addAttribute("passwordChangeDto", new PasswordChangeDto());
            return "profile/edit";
        }

        try {
            userService.updateProfile(currentUsername, editDto);
            redirectAttributes.addFlashAttribute("successMessage", "Profile updated successfully!");
            return "redirect:/profile/" + currentUsername;
        } catch (Exception e) {
            log.error("Failed to update profile", e);
            model.addAttribute("errorMessage", "Error updating profile: " + e.getMessage());
            model.addAttribute("profile", userService.getUserProfile(currentUsername, currentUsername));
            model.addAttribute("passwordChangeDto", new PasswordChangeDto());
            return "profile/edit";
        }
    }

    @PostMapping("/change-password")
    public String changePassword(@Valid @ModelAttribute("passwordChangeDto") PasswordChangeDto passwordDto,
                                 BindingResult bindingResult,
                                 @AuthenticationPrincipal UserDetails userDetails,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        String currentUsername = userDetails.getUsername();
        if (bindingResult.hasErrors()) {
            UserProfileDto profile = userService.getUserProfile(currentUsername, currentUsername);
            model.addAttribute("profile", profile);
            model.addAttribute("profileEditDto", ProfileEditDto.builder()
                    .firstName(profile.getFirstName())
                    .lastName(profile.getLastName())
                    .bio(profile.getBio())
                    .build());
            return "profile/edit";
        }

        try {
            userService.changePassword(currentUsername, passwordDto);
            redirectAttributes.addFlashAttribute("successMessage", "Password changed successfully!");
            return "redirect:/profile/" + currentUsername;
        } catch (BadRequestException ex) {
            redirectAttributes.addFlashAttribute("passwordError", ex.getMessage());
            return "redirect:/profile/edit";
        }
    }

    @PostMapping("/{username}/follow")
    public String toggleFollow(@PathVariable("username") String targetUsername,
                               @AuthenticationPrincipal UserDetails userDetails,
                               RedirectAttributes redirectAttributes) {
        String currentUsername = userDetails.getUsername();
        boolean followed = followService.toggleFollow(targetUsername, currentUsername);
        String msg = followed ? "Now following " + targetUsername : "Unfollowed " + targetUsername;
        redirectAttributes.addFlashAttribute("infoMessage", msg);
        return "redirect:/profile/" + targetUsername;
    }

    @GetMapping("/{username}/followers")
    public String viewFollowers(@PathVariable("username") String username,
                                @AuthenticationPrincipal UserDetails userDetails,
                                Model model) {
        String currentUsername = userDetails.getUsername();
        List<UserProfileDto> followers = followService.getFollowers(username, currentUsername);
        model.addAttribute("usersList", followers);
        model.addAttribute("listTitle", "Followers of " + username);
        return "profile/user-list";
    }

    @GetMapping("/{username}/following")
    public String viewFollowing(@PathVariable("username") String username,
                                @AuthenticationPrincipal UserDetails userDetails,
                                Model model) {
        String currentUsername = userDetails.getUsername();
        List<UserProfileDto> following = followService.getFollowing(username, currentUsername);
        model.addAttribute("usersList", following);
        model.addAttribute("listTitle", username + " is Following");
        return "profile/user-list";
    }
}
