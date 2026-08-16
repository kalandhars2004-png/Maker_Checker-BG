package com.linkedinclone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreatePostRequest {
    private Long userId;
    private String content;
    private String imageUrl;
}
