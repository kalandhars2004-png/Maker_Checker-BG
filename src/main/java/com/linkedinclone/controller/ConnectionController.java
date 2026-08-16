package com.linkedinclone.controller;

import com.linkedinclone.dto.ConnectionResponse;
import com.linkedinclone.dto.SendConnectionRequest;
import com.linkedinclone.entity.Connection;
import com.linkedinclone.service.ConnectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/connections")
public class ConnectionController {
    private final ConnectionService connectionService;

    public ConnectionController(ConnectionService connectionService) {
        this.connectionService = connectionService;
    }

    @PostMapping("/send")
    public ResponseEntity<Connection> sendRequest(@RequestBody SendConnectionRequest request) {
        return ResponseEntity.ok(connectionService.sendRequest(request));
    }

    @PostMapping("/accept/{connectionId}")
    public ResponseEntity<Connection> acceptRequest(@PathVariable Long connectionId) {
        return ResponseEntity.ok(connectionService.acceptRequest(connectionId));
    }

    @PostMapping("/reject/{connectionId}")
    public ResponseEntity<Connection> rejectRequest(@PathVariable Long connectionId) {
        return ResponseEntity.ok(connectionService.rejectRequest(connectionId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ConnectionResponse>> getConnections(@PathVariable Long userId) {
        return ResponseEntity.ok(connectionService.getConnections(userId));
    }

    @GetMapping("/pending/{userId}")
    public ResponseEntity<List<ConnectionResponse>> getPendingRequests(@PathVariable Long userId) {
        return ResponseEntity.ok(connectionService.getPendingRequests(userId));
    }
}
