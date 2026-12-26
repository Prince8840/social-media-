package com.connectsphere.controller;

import com.connectsphere.dto.PostCreateDto;
import com.connectsphere.dto.PostResponseDto;
import com.connectsphere.service.MessageService;
import com.connectsphere.service.NotificationService;
import com.connectsphere.service.PostService;
import com.connectsphere.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/posts")
public class PostController {

    private static final Logger log = LoggerFactory.getLogger(PostController.class);

    private final PostService postService;
    private final UserService userService;
    private final NotificationService notificationService;
    private final MessageService messageService;

    public PostController(PostService postService, UserService userService, NotificationService notificationService, MessageService messageService) {
        this.postService = postService;
        this.userService = userService;
        this.notificationService = notificationService;
        this.messageService = messageService;
    }

    @PostMapping("/create")
    public String createPost(@Valid @ModelAttribute("postCreateDto") PostCreateDto createDto,
                             BindingResult bindingResult,
                             @AuthenticationPrincipal UserDetails userDetails,
                             RedirectAttributes redirectAttributes) {
        String username = userDetails.getUsername();
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Post content cannot be empty.");
            return "redirect:/feed";
        }

        try {
            postService.createPost(createDto, username);
            redirectAttributes.addFlashAttribute("successMessage", "Post published successfully!");
        } catch (Exception e) {
            log.error("Failed to create post", e);
            redirectAttributes.addFlashAttribute("errorMessage", "Error creating post: " + e.getMessage());
        }
        return "redirect:/feed";
    }

    @GetMapping("/{id}")
    public String viewPost(@PathVariable("id") Long id,
                           @AuthenticationPrincipal UserDetails userDetails,
                           Model model) {
        String currentUsername = userDetails.getUsername();
        PostResponseDto post = postService.getPostById(id, currentUsername);
        model.addAttribute("post", post);
        model.addAttribute("currentUser", userService.getUserProfile(currentUsername, currentUsername));
        model.addAttribute("unreadNotificationCount", notificationService.getUnreadNotificationCount(currentUsername));
        model.addAttribute("unreadMessageCount", messageService.getUnreadMessageCount(currentUsername));
        return "posts/view";
    }

    @PostMapping("/{id}/delete")
    public String deletePost(@PathVariable("id") Long id,
                             @AuthenticationPrincipal UserDetails userDetails,
                             RedirectAttributes redirectAttributes) {
        String username = userDetails.getUsername();
        postService.deletePost(id, username);
        redirectAttributes.addFlashAttribute("infoMessage", "Post deleted successfully.");
        return "redirect:/feed";
    }
}
