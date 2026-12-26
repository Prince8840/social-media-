package com.connectsphere.controller;

import com.connectsphere.constants.AppConstants;
import com.connectsphere.dto.PostCreateDto;
import com.connectsphere.dto.PostResponseDto;
import com.connectsphere.dto.UserProfileDto;
import com.connectsphere.service.MessageService;
import com.connectsphere.service.NotificationService;
import com.connectsphere.service.PostService;
import com.connectsphere.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FeedController {

    private final PostService postService;
    private final UserService userService;
    private final NotificationService notificationService;
    private final MessageService messageService;

    public FeedController(PostService postService, UserService userService, NotificationService notificationService, MessageService messageService) {
        this.postService = postService;
        this.userService = userService;
        this.notificationService = notificationService;
        this.messageService = messageService;
    }

    @GetMapping("/feed")
    public String showFeed(@RequestParam(value = "page", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
                           @RequestParam(value = "size", defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
                           @AuthenticationPrincipal UserDetails userDetails,
                           Model model) {
        String username = userDetails.getUsername();
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        Page<PostResponseDto> postsPage = postService.getUserFeed(username, pageable);
        UserProfileDto currentUserProfile = userService.getUserProfile(username, username);

        model.addAttribute("postsPage", postsPage);
        model.addAttribute("currentUser", currentUserProfile);
        model.addAttribute("postCreateDto", new PostCreateDto());
        model.addAttribute("unreadNotificationCount", notificationService.getUnreadNotificationCount(username));
        model.addAttribute("unreadMessageCount", messageService.getUnreadMessageCount(username));

        return "feed/index";
    }
}
