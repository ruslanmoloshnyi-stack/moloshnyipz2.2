package com.ua.autoparts.repository.jpa;
import com.ua.autoparts.domain.Part;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PartJpaRepository extends JpaRepository<Part, Long> {}
