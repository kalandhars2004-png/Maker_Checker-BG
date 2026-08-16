package com.linkedinclone.dto;

import com.linkedinclone.enumeration.ConnectionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateProfileRequest {
    private String name;
    private String headline;
    private String company;
    private String location;
    private String profilePictureUrl;
}
