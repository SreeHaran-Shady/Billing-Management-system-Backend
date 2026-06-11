package com.example.manufacturingbilling.repository;

import com.example.manufacturingbilling.model.Part;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PartRepository extends JpaRepository<Part, Long> {
    Optional<Part> findByPartNo(String partNo);
    boolean existsByPartNo(String partNo);
}
