package com.sukshma.verify.repository;
import com.sukshma.verify.model.Certificate; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface CertificateRepository extends JpaRepository<Certificate,Long> { Optional<Certificate> findByRequestId(Long requestId); Optional<Certificate> findByCertificateNumber(String number); List<Certificate> findByRequestCustomerId(Long customerId); }
