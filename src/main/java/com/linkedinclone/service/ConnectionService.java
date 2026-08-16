package com.linkedinclone.service;

import com.linkedinclone.dto.ConnectionResponse;
import com.linkedinclone.dto.SendConnectionRequest;
import com.linkedinclone.entity.Connection;
import com.linkedinclone.entity.User;
import com.linkedinclone.enumeration.ConnectionStatus;
import com.linkedinclone.repository.ConnectionRepository;
import com.linkedinclone.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConnectionService {
    private final ConnectionRepository connectionRepository;
    private final UserRepository userRepository;

    public ConnectionService(ConnectionRepository connectionRepository, UserRepository userRepository) {
        this.connectionRepository = connectionRepository;
        this.userRepository = userRepository;
    }

    public Connection sendRequest(SendConnectionRequest request) {
        User sender = userRepository.findById(request.getSenderId())
                .orElseThrow(() -> new RuntimeException("Sender not found"));
        User receiver = userRepository.findById(request.getReceiverId())
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        if (connectionRepository.findBySenderIdAndReceiverId(request.getSenderId(), request.getReceiverId()).isPresent()) {
            throw new RuntimeException("Connection request already exists");
        }

        Connection connection = Connection.builder()
                .sender(sender)
                .receiver(receiver)
                .status(ConnectionStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        return connectionRepository.save(connection);
    }

    public Connection acceptRequest(Long connectionId) {
        Connection connection = connectionRepository.findById(connectionId)
                .orElseThrow(() -> new RuntimeException("Connection not found"));
        connection.setStatus(ConnectionStatus.ACCEPTED);
        return connectionRepository.save(connection);
    }

    public Connection rejectRequest(Long connectionId) {
        Connection connection = connectionRepository.findById(connectionId)
                .orElseThrow(() -> new RuntimeException("Connection not found"));
        connection.setStatus(ConnectionStatus.REJECTED);
        return connectionRepository.save(connection);
    }

    public List<ConnectionResponse> getConnections(Long userId) {
        return connectionRepository.findBySenderIdAndStatus(userId, ConnectionStatus.ACCEPTED).stream()
                .map(c -> toResponse(c))
                .collect(Collectors.toList());
    }

    public List<ConnectionResponse> getPendingRequests(Long userId) {
        return connectionRepository.findByReceiverIdAndStatus(userId, ConnectionStatus.PENDING).stream()
                .map(c -> toResponse(c))
                .collect(Collectors.toList());
    }

    private ConnectionResponse toResponse(Connection c) {
        return new ConnectionResponse(
                c.getId(),
                c.getSender().getId(),
                c.getSender().getName(),
                c.getReceiver().getId(),
                c.getReceiver().getName(),
                c.getStatus(),
                c.getCreatedAt()
        );
    }
}
