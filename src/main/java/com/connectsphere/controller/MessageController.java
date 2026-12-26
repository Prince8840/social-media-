package com.connectsphere.controller;

import com.connectsphere.dto.MessageDto;
import com.connectsphere.dto.UserProfileDto;
import com.connectsphere.service.MessageService;
import com.connectsphere.service.NotificationService;
import com.connectsphere.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/messages")
public class MessageController {

    private final MessageService messageService;
    private final UserService userService;
    private final NotificationService notificationService;

    public MessageController(MessageService messageService, UserService userService, NotificationService notificationService) {
        this.messageService = messageService;
        this.userService = userService;
        this.notificationService = notificationService;
    }

    @GetMapping
    public String showInbox(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        String currentUsername = userDetails.getUsername();
        List<UserProfileDto> recentPartners = messageService.getRecentChatPartners(currentUsername);
        List<UserProfileDto> availableUsers = userService.getAllUsersExcept(currentUsername);

        model.addAttribute("recentPartners", recentPartners);
        model.addAttribute("availableUsers", availableUsers);
        model.addAttribute("currentUser", userService.getUserProfile(currentUsername, currentUsername));
        model.addAttribute("unreadNotificationCount", notificationService.getUnreadNotificationCount(currentUsername));
        model.addAttribute("unreadMessageCount", messageService.getUnreadMessageCount(currentUsername));

        return "messages/inbox";
    }

    @GetMapping("/{username}")
    public String showConversation(@PathVariable("username") String partnerUsername,
                                   @AuthenticationPrincipal UserDetails userDetails,
                                   Model model) {
        String currentUsername = userDetails.getUsername();
        UserProfileDto partner = userService.getUserProfile(partnerUsername, currentUsername);
        List<MessageDto> conversation = messageService.getConversation(currentUsername, partnerUsername);
        List<UserProfileDto> recentPartners = messageService.getRecentChatPartners(currentUsername);
        List<UserProfileDto> availableUsers = userService.getAllUsersExcept(currentUsername);

        model.addAttribute("partner", partner);
        model.addAttribute("messagesList", conversation);
        model.addAttribute("recentPartners", recentPartners);
        model.addAttribute("availableUsers", availableUsers);
        MessageDto newMessageDto = new MessageDto();
        newMessageDto.setRecipientId(partner.getId());
        model.addAttribute("newMessageDto", newMessageDto);
        model.addAttribute("currentUser", userService.getUserProfile(currentUsername, currentUsername));
        model.addAttribute("unreadNotificationCount", notificationService.getUnreadNotificationCount(currentUsername));
        model.addAttribute("unreadMessageCount", messageService.getUnreadMessageCount(currentUsername));

        return "messages/conversation";
    }

    @PostMapping("/send")
    public String sendMessage(@Valid @ModelAttribute("newMessageDto") MessageDto messageDto,
                               BindingResult bindingResult,
                               @AuthenticationPrincipal UserDetails userDetails,
                               RedirectAttributes redirectAttributes) {
        String currentUsername = userDetails.getUsername();
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Message content cannot be empty.");
            return "redirect:/messages";
        }

        MessageDto sent = messageService.sendMessage(messageDto, currentUsername);
        return "redirect:/messages/" + sent.getRecipientUsername();
    }
}
