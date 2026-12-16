package com.sukshma.verify.repository;
import com.sukshma.verify.model.InspectionReading; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface InspectionReadingRepository extends JpaRepository<InspectionReading,Long> { List<InspectionReading> findByRequestId(Long requestId); }
