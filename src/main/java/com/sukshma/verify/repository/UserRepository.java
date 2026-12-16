package com.sukshma.verify.repository;
import com.sukshma.verify.model.AppUser; import com.sukshma.verify.model.Role; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface UserRepository extends JpaRepository<AppUser,Long> { Optional<AppUser> findByEmail(String email); List<AppUser> findByRole(Role role); }
