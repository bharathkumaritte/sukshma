package com.sukshma.verify.repository;
import com.sukshma.verify.model.Instrument; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface InstrumentRepository extends JpaRepository<Instrument,Long> { List<Instrument> findByOwnerId(Long ownerId); Optional<Instrument> findByIdAndOwnerId(Long id,Long ownerId); boolean existsBySerialNumberIgnoreCase(String serialNumber); }
