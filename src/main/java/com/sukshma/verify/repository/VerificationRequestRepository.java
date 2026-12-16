package com.sukshma.verify.repository;
import com.sukshma.verify.model.VerificationRequest; import com.sukshma.verify.model.RequestStatus; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface VerificationRequestRepository extends JpaRepository<VerificationRequest,Long> { List<VerificationRequest> findByCustomerId(Long id); List<VerificationRequest> findByOfficerId(Long id); List<VerificationRequest> findByStatus(RequestStatus status); }
