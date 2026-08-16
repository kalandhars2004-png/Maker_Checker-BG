package com.linkedinclone.service;

import com.linkedinclone.entity.Like;
import com.linkedinclone.entity.Post;
import com.linkedinclone.entity.User;
import com.linkedinclone.repository.CommentRepository;
import com.linkedinclone.repository.LikeRepository;
import com.linkedinclone.repository.PostRepository;
import com.linkedinclone.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class EngagementService {
    private final LikeRepository likeRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;

    public EngagementService(LikeRepository likeRepository, PostRepository postRepository, UserRepository userRepository, CommentRepository commentRepository) {
        this.likeRepository = likeRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.commentRepository = commentRepository;
    }

    public void likePost(Long postId, Long userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (likeRepository.findByPostIdAndUserId(postId, userId).isPresent()) {
            throw new RuntimeException("Already liked");
        }

        Like like = Like.builder()
                .post(post)
                .user(user)
                .createdAt(java.time.LocalDateTime.now())
                .build();
        likeRepository.save(like);
    }

    public void unlikePost(Long postId, Long userId) {
        Like like = likeRepository.findByPostIdAndUserId(postId, userId)
                .orElseThrow(() -> new RuntimeException("Not liked"));
        likeRepository.delete(like);
    }

    public long getLikesCount(Long postId) {
        return likeRepository.countByPostId(postId);
    }

    public boolean isLikedByUser(Long postId, Long userId) {
        return likeRepository.findByPostIdAndUserId(postId, userId).isPresent();
    }

    public long getCommentsCount(Long postId) {
        return commentRepository.countByPostId(postId);
    }
}
