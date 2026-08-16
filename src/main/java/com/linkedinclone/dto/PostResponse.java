package com.linkedinclone.dto;

import com.linkedinclone.entity.Post;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class PostResponse {
    private Long id;
    private Long userId;
    private String userName;
    private String userHeadline;
    private String content;
    private String imageUrl;
    private long likesCount;
    private long commentsCount;
    private boolean likedByMe;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static PostResponse from(Post post, long likesCount, long commentsCount, boolean likedByMe) {
        return new PostResponse(
                post.getId(),
                post.getUser().getId(),
                post.getUser().getName(),
                post.getUser().getHeadline(),
                post.getContent(),
                post.getImageUrl(),
                likesCount,
                commentsCount,
                likedByMe,
                post.getCreatedAt(),
                post.getUpdatedAt()
        );
    }
}
