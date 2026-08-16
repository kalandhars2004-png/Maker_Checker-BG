package com.linkedinclone.controller;

import com.linkedinclone.service.EngagementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/engagement")
public class EngagementController {
    private final EngagementService engagementService;

    public EngagementController(EngagementService engagementService) {
        this.engagementService = engagementService;
    }

    @PostMapping("/like/{postId}/user/{userId}")
    public ResponseEntity<Void> likePost(@PathVariable Long postId, @PathVariable Long userId) {
        engagementService.likePost(postId, userId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/like/{postId}/user/{userId}")
    public ResponseEntity<Void> unlikePost(@PathVariable Long postId, @PathVariable Long userId) {
        engagementService.unlikePost(postId, userId);
        return ResponseEntity.ok().build();
    }
}
