package com.connectsphere.controller;

import com.connectsphere.constants.AppConstants;
import com.connectsphere.dto.NotificationDto;
import com.connectsphere.service.MessageService;
import com.connectsphere.service.NotificationService;
import com.connectsphere.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    private final UserService userService;
    private final MessageService messageService;

    public NotificationController(NotificationService notificationService, UserService userService, MessageService messageService) {
        this.notificationService = notificationService;
        this.userService = userService;
        this.messageService = messageService;
    }

    @GetMapping
    public String showNotifications(@RequestParam(value = "page", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
                                    @AuthenticationPrincipal UserDetails userDetails,
                                    Model model) {
        String currentUsername = userDetails.getUsername();
        Pageable pageable = PageRequest.of(page, 15, Sort.by("createdAt").descending());

        Page<NotificationDto> notificationsPage = notificationService.getUserNotificationsPaged(currentUsername, pageable);

        model.addAttribute("notificationsPage", notificationsPage);
        model.addAttribute("currentUser", userService.getUserProfile(currentUsername, currentUsername));
        model.addAttribute("unreadNotificationCount", notificationService.getUnreadNotificationCount(currentUsername));
        model.addAttribute("unreadMessageCount", messageService.getUnreadMessageCount(currentUsername));

        return "notifications/list";
    }

    @PostMapping("/{id}/read")
    public String markNotificationRead(@PathVariable("id") Long id,
                                       @AuthenticationPrincipal UserDetails userDetails) {
        String currentUsername = userDetails.getUsername();
        notificationService.markAsRead(id, currentUsername);
        return "redirect:/notifications";
    }

    @PostMapping("/read-all")
    public String markAllNotificationsRead(@AuthenticationPrincipal UserDetails userDetails) {
        String currentUsername = userDetails.getUsername();
        notificationService.markAllAsRead(currentUsername);
        return "redirect:/notifications";
    }
}
