package com.linkedinclone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserSummaryResponse {
    private Long id;
    private String name;
    private String headline;
    private String company;
    private String location;
    private String profilePictureUrl;
}
