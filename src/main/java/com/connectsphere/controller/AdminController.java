package com.connectsphere.controller;

import com.connectsphere.constants.AppConstants;
import com.connectsphere.dto.AdminStatsDto;
import com.connectsphere.dto.AdminUserDto;
import com.connectsphere.dto.PostResponseDto;
import com.connectsphere.entity.AuditLog;
import com.connectsphere.service.AdminService;
import com.connectsphere.service.AuditLogService;
import com.connectsphere.service.PostService;
import com.connectsphere.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;
    private final UserService userService;
    private final PostService postService;
    private final AuditLogService auditLogService;

    public AdminController(AdminService adminService, UserService userService, PostService postService, AuditLogService auditLogService) {
        this.adminService = adminService;
        this.userService = userService;
        this.postService = postService;
        this.auditLogService = auditLogService;
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        String currentUsername = userDetails.getUsername();
        AdminStatsDto stats = adminService.getPlatformStats();

        model.addAttribute("stats", stats);
        model.addAttribute("currentUser", userService.getUserProfile(currentUsername, currentUsername));
        return "admin/dashboard";
    }

    @GetMapping("/users")
    public String manageUsers(@RequestParam(value = "page", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
                              @AuthenticationPrincipal UserDetails userDetails,
                              Model model) {
        String currentUsername = userDetails.getUsername();
        Pageable pageable = PageRequest.of(page, 15, Sort.by("createdAt").descending());
        Page<AdminUserDto> usersPage = adminService.getAllUsers(pageable);

        model.addAttribute("usersPage", usersPage);
        model.addAttribute("currentUser", userService.getUserProfile(currentUsername, currentUsername));
        return "admin/users";
    }

    @PostMapping("/users/{id}/toggle-status")
    public String toggleUserStatus(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        adminService.toggleUserStatus(id);
        redirectAttributes.addFlashAttribute("successMessage", "User status updated.");
        return "redirect:/admin/users";
    }

    @PostMapping("/users/{id}/toggle-lock")
    public String toggleUserLock(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        adminService.toggleUserLock(id);
        redirectAttributes.addFlashAttribute("successMessage", "User lock state updated.");
        return "redirect:/admin/users";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        adminService.deleteUser(id);
        redirectAttributes.addFlashAttribute("infoMessage", "User account removed.");
        return "redirect:/admin/users";
    }

    @GetMapping("/posts")
    public String managePosts(@RequestParam(value = "page", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
                              @AuthenticationPrincipal UserDetails userDetails,
                              Model model) {
        String currentUsername = userDetails.getUsername();
        Pageable pageable = PageRequest.of(page, 15, Sort.by("createdAt").descending());
        Page<PostResponseDto> postsPage = postService.getUserFeed(currentUsername, pageable);

        model.addAttribute("postsPage", postsPage);
        model.addAttribute("currentUser", userService.getUserProfile(currentUsername, currentUsername));
        return "admin/posts";
    }

    @GetMapping("/audit-logs")
    public String viewAuditLogs(@RequestParam(value = "page", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER) int page,
                                @AuthenticationPrincipal UserDetails userDetails,
                                Model model) {
        String currentUsername = userDetails.getUsername();
        Pageable pageable = PageRequest.of(page, 20, Sort.by("timestamp").descending());
        Page<AuditLog> auditLogs = auditLogService.getAuditLogs(pageable);

        model.addAttribute("auditLogsPage", auditLogs);
        model.addAttribute("currentUser", userService.getUserProfile(currentUsername, currentUsername));
        return "admin/reports";
    }
}
