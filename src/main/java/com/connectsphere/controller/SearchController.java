package com.connectsphere.controller;

import com.connectsphere.constants.AppConstants;
import com.connectsphere.dto.PostResponseDto;
import com.connectsphere.dto.UserProfileDto;
import com.connectsphere.service.MessageService;
import com.connectsphere.service.NotificationService;
import com.connectsphere.service.PostService;
import com.connectsphere.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SearchController {

    private final UserService userService;
    private final PostService postService;
    private final NotificationService notificationService;
    private final MessageService messageService;

    public SearchController(UserService userService, PostService postService, NotificationService notificationService, MessageService messageService) {
        this.userService = userService;
        this.postService = postService;
        this.notificationService = notificationService;
        this.messageService = messageService;
    }

    @GetMapping("/search")
    public String search(@RequestParam(value = "q", required = false) String query,
                         @RequestParam(value = "type", defaultValue = "users") String type,
                         @RequestParam(value = "page", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
                         @AuthenticationPrincipal UserDetails userDetails,
                         Model model) {
        String currentUsername = userDetails.getUsername();
        Pageable pageable = PageRequest.of(page, 10);

        if (query != null && !query.trim().isEmpty()) {
            String cleanQuery = query.trim();
            if ("posts".equalsIgnoreCase(type)) {
                Page<PostResponseDto> postsPage = postService.searchPosts(cleanQuery, currentUsername, pageable);
                model.addAttribute("postsPage", postsPage);
            } else {
                Page<UserProfileDto> usersPage = userService.searchUsers(cleanQuery, currentUsername, pageable);
                model.addAttribute("usersPage", usersPage);
            }
        }

        model.addAttribute("query", query);
        model.addAttribute("searchType", type);
        model.addAttribute("currentUser", userService.getUserProfile(currentUsername, currentUsername));
        model.addAttribute("unreadNotificationCount", notificationService.getUnreadNotificationCount(currentUsername));
        model.addAttribute("unreadMessageCount", messageService.getUnreadMessageCount(currentUsername));

        return "search/results";
    }
}
