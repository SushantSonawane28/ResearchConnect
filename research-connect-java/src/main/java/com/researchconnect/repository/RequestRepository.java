package com.researchconnect.repository;

import com.researchconnect.model.CollaborationRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RequestRepository extends JpaRepository<CollaborationRequest, Long> {
    List<CollaborationRequest> findByReceiverIdOrSenderId(Long receiverId, Long senderId);
}
