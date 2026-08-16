package com.linkedinclone.service;

import com.linkedinclone.dto.CreatePostRequest;
import com.linkedinclone.dto.PostResponse;
import com.linkedinclone.entity.Post;
import com.linkedinclone.entity.User;
import com.linkedinclone.enumeration.ConnectionStatus;
import com.linkedinclone.repository.ConnectionRepository;
import com.linkedinclone.repository.PostRepository;
import com.linkedinclone.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final ConnectionRepository connectionRepository;
    private final EngagementService engagementService;

    public PostService(PostRepository postRepository, UserRepository userRepository, ConnectionRepository connectionRepository, EngagementService engagementService) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.connectionRepository = connectionRepository;
        this.engagementService = engagementService;
    }

    public Post createPost(CreatePostRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Post post = Post.builder()
                .user(user)
                .content(request.getContent())
                .imageUrl(request.getImageUrl())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        return postRepository.save(post);
    }

    public List<PostResponse> getFeed(Long userId) {
        List<Long> connectionIds = connectionRepository.findBySenderIdAndStatus(userId, ConnectionStatus.ACCEPTED).stream()
                .map(c -> c.getReceiver().getId())
                .collect(Collectors.toList());
        connectionIds.add(userId);

        return postRepository.findByUserIdInOrderByCreatedAtDesc(connectionIds).stream()
                .map(post -> PostResponse.from(
                        post,
                        engagementService.getLikesCount(post.getId()),
                        engagementService.getCommentsCount(post.getId()),
                        engagementService.isLikedByUser(post.getId(), userId)
                ))
                .collect(Collectors.toList());
    }

    public List<PostResponse> getUserPosts(Long userId) {
        return postRepository.findByUserId(userId).stream()
                .map(post -> PostResponse.from(
                        post,
                        engagementService.getLikesCount(post.getId()),
                        engagementService.getCommentsCount(post.getId()),
                        false
                ))
                .collect(Collectors.toList());
    }

    public List<PostResponse> getAllPosts() {
        return postRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(post -> PostResponse.from(
                        post,
                        engagementService.getLikesCount(post.getId()),
                        engagementService.getCommentsCount(post.getId()),
                        false
                ))
                .collect(Collectors.toList());
    }
}
