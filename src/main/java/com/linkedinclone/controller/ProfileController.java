package com.linkedinclone.controller;

import com.linkedinclone.dto.UpdateProfileRequest;
import com.linkedinclone.dto.UserSummaryResponse;
import com.linkedinclone.entity.User;
import com.linkedinclone.service.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {
    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getProfile(@PathVariable Long userId) {
        return ResponseEntity.ok(profileService.getProfile(userId));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<User> updateProfile(@PathVariable Long userId, @RequestBody UpdateProfileRequest request) {
        return ResponseEntity.ok(profileService.updateProfile(userId, request));
    }

    @GetMapping("/summary/{userId}")
    public ResponseEntity<UserSummaryResponse> getUserSummary(@PathVariable Long userId) {
        return ResponseEntity.ok(profileService.getUserSummary(userId));
    }
}
