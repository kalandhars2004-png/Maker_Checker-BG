package com.linkedinclone.dto;

import com.linkedinclone.enumeration.ConnectionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SendConnectionRequest {
    private Long senderId;
    private Long receiverId;
}
