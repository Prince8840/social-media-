package com.connectsphere.controller;

import com.connectsphere.service.LikeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/likes")
public class LikeController {

    private final LikeService likeService;

    public LikeController(LikeService likeService) {
        this.likeService = likeService;
    }

    @PostMapping("/toggle/{postId}")
    public ResponseEntity<Map<String, Object>> toggleLike(@PathVariable("postId") Long postId,
                                                          @AuthenticationPrincipal UserDetails userDetails) {
        String username = userDetails.getUsername();
        boolean liked = likeService.toggleLike(postId, username);

        Map<String, Object> response = new HashMap<>();
        response.put("liked", liked);
        response.put("postId", postId);

        return ResponseEntity.ok(response);
    }
}
