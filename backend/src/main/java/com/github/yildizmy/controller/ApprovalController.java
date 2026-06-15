package com.github.yildizmy.controller;

import com.github.yildizmy.domain.enums.ApprovalStatus;
import com.github.yildizmy.dto.request.ApprovalActionRequest;
import com.github.yildizmy.dto.request.ApprovalCancelRequest;
import com.github.yildizmy.dto.request.ApprovalRequestRequest;
import com.github.yildizmy.dto.response.ApprovalRequestResponse;
import com.github.yildizmy.dto.response.CommandResponse;
import com.github.yildizmy.service.ApprovalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/approvals")
@RequiredArgsConstructor
public class ApprovalController {

    private final ApprovalService approvalService;

    @PreAuthorize("hasRole(T(com.github.yildizmy.domain.enums.RoleType).ROLE_USER)")
    @GetMapping("/{id}")
    public ResponseEntity<ApprovalRequestResponse> findById(@PathVariable long id) {
        final ApprovalRequestResponse response = approvalService.findById(id);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole(T(com.github.yildizmy.domain.enums.RoleType).ROLE_USER)")
    @GetMapping("/reference/{referenceNumber}")
    public ResponseEntity<ApprovalRequestResponse> findByReferenceNumber(@PathVariable UUID referenceNumber) {
        final ApprovalRequestResponse response = approvalService.findByReferenceNumber(referenceNumber);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole(T(com.github.yildizmy.domain.enums.RoleType).ROLE_ADMIN)")
    @GetMapping
    public ResponseEntity<Page<ApprovalRequestResponse>> findAll(Pageable pageable) {
        final Page<ApprovalRequestResponse> response = approvalService.findAll(pageable);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole(T(com.github.yildizmy.domain.enums.RoleType).ROLE_USER)")
    @GetMapping("/status/{status}")
    public ResponseEntity<Page<ApprovalRequestResponse>> findByStatus(@PathVariable ApprovalStatus status, Pageable pageable) {
        final Page<ApprovalRequestResponse> response = approvalService.findByStatus(status, pageable);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole(T(com.github.yildizmy.domain.enums.RoleType).ROLE_USER)")
    @GetMapping("/users/{userId}")
    public ResponseEntity<Page<ApprovalRequestResponse>> findByUserId(@PathVariable Long userId, Pageable pageable) {
        final Page<ApprovalRequestResponse> response = approvalService.findByUserId(userId, pageable);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole(T(com.github.yildizmy.domain.enums.RoleType).ROLE_USER)")
    @PostMapping
    public ResponseEntity<CommandResponse> create(@Valid @RequestBody ApprovalRequestRequest request) {
        final CommandResponse response = approvalService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasRole(T(com.github.yildizmy.domain.enums.RoleType).ROLE_ADMIN)")
    @PostMapping("/approve")
    public ResponseEntity<CommandResponse> approve(@Valid @RequestBody ApprovalActionRequest request) {
        final CommandResponse response = approvalService.approve(request);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole(T(com.github.yildizmy.domain.enums.RoleType).ROLE_ADMIN)")
    @PostMapping("/reject")
    public ResponseEntity<CommandResponse> reject(@Valid @RequestBody ApprovalActionRequest request) {
        final CommandResponse response = approvalService.reject(request);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole(T(com.github.yildizmy.domain.enums.RoleType).ROLE_USER)")
    @PostMapping("/cancel")
    public ResponseEntity<CommandResponse> cancel(@Valid @RequestBody ApprovalCancelRequest request) {
        final CommandResponse response = approvalService.cancel(request.getReferenceNumber(), request.getRequesterId());
        return ResponseEntity.ok(response);
    }
}
