package com.ua.autoparts.repository;
import com.ua.autoparts.domain.Part;
import java.util.*;
public interface PartRepository {
    List<Part> findAll();
    org.springframework.data.domain.Page<Part> findPage(org.springframework.data.domain.Pageable pageable);
    Optional<Part> findById(Long id);
    Part save(Part part);
    void deleteById(Long id);
    void deleteAll();
}
