package com.linkedinclone.dto;

import com.linkedinclone.enumeration.ConnectionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ConnectionResponse {
    private Long id;
    private Long senderId;
    private String senderName;
    private Long receiverId;
    private String receiverName;
    private ConnectionStatus status;
    private LocalDateTime createdAt;
}
