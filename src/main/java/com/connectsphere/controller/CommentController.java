package com.connectsphere.controller;

import com.connectsphere.dto.CommentDto;
import com.connectsphere.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/add")
    public String addComment(@RequestParam("postId") Long postId,
                             @RequestParam("content") String content,
                             @AuthenticationPrincipal UserDetails userDetails,
                             RedirectAttributes redirectAttributes) {
        String username = userDetails.getUsername();
        commentService.addComment(postId, content, username);
        redirectAttributes.addFlashAttribute("successMessage", "Comment added.");
        return "redirect:/posts/" + postId;
    }

    @PostMapping("/api/add")
    @ResponseBody
    public ResponseEntity<CommentDto> addCommentJson(@RequestParam("postId") Long postId,
                                                      @RequestParam("content") String content,
                                                      @AuthenticationPrincipal UserDetails userDetails) {
        String username = userDetails.getUsername();
        CommentDto commentDto = commentService.addComment(postId, content, username);
        return ResponseEntity.ok(commentDto);
    }

    @PostMapping("/{id}/delete")
    public String deleteComment(@PathVariable("id") Long commentId,
                                @RequestParam("postId") Long postId,
                                @AuthenticationPrincipal UserDetails userDetails,
                                RedirectAttributes redirectAttributes) {
        String username = userDetails.getUsername();
        commentService.deleteComment(commentId, username);
        redirectAttributes.addFlashAttribute("infoMessage", "Comment deleted.");
        return "redirect:/posts/" + postId;
    }
}
