package com.linkedinclone.repository;

import com.linkedinclone.entity.Connection;
import com.linkedinclone.enumeration.ConnectionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ConnectionRepository extends JpaRepository<Connection, Long> {
    List<Connection> findBySenderId(Long senderId);
    List<Connection> findByReceiverId(Long receiverId);
    Optional<Connection> findBySenderIdAndReceiverId(Long senderId, Long receiverId);
    List<Connection> findByStatus(ConnectionStatus status);
    List<Connection> findBySenderIdAndStatus(Long senderId, ConnectionStatus status);
    List<Connection> findByReceiverIdAndStatus(Long receiverId, ConnectionStatus status);
    long countBySenderIdAndStatus(Long senderId, ConnectionStatus status);
    long countByReceiverIdAndStatus(Long receiverId, ConnectionStatus status);
}
