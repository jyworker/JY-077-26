package com.github.yildizmy.repository;

import com.github.yildizmy.domain.entity.ApprovalRequest;
import com.github.yildizmy.domain.enums.ApprovalStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ApprovalRequestRepository extends JpaRepository<ApprovalRequest, Long> {

    Optional<ApprovalRequest> findByReferenceNumber(UUID referenceNumber);

    Page<ApprovalRequest> findByStatus(ApprovalStatus status, Pageable pageable);

    Page<ApprovalRequest> findByRequesterId(Long requesterId, Pageable pageable);

    @Query("SELECT ar FROM ApprovalRequest ar WHERE ar.status = :status AND ar.expiresAt < :now")
    List<ApprovalRequest> findExpiredPendingRequests(@Param("status") ApprovalStatus status, @Param("now") Instant now);

    @Query("SELECT ar FROM ApprovalRequest ar WHERE ar.requester.id = :userId OR ar.firstApprover.id = :userId OR ar.secondApprover.id = :userId")
    Page<ApprovalRequest> findAllByUserId(@Param("userId") Long userId, Pageable pageable);
}
