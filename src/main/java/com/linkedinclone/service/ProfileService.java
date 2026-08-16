package com.linkedinclone.service;

import com.linkedinclone.dto.UpdateProfileRequest;
import com.linkedinclone.dto.UserSummaryResponse;
import com.linkedinclone.entity.User;
import com.linkedinclone.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {
    private final UserRepository userRepository;

    public ProfileService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getProfile(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User updateProfile(Long userId, UpdateProfileRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (request.getName() != null) user.setName(request.getName());
        if (request.getHeadline() != null) user.setHeadline(request.getHeadline());
        if (request.getCompany() != null) user.setCompany(request.getCompany());
        if (request.getLocation() != null) user.setLocation(request.getLocation());
        if (request.getProfilePictureUrl() != null) user.setProfilePictureUrl(request.getProfilePictureUrl());
        return userRepository.save(user);
    }

    public UserSummaryResponse getUserSummary(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return new UserSummaryResponse(
                user.getId(),
                user.getName(),
                user.getHeadline(),
                user.getCompany(),
                user.getLocation(),
                user.getProfilePictureUrl()
        );
    }
}
