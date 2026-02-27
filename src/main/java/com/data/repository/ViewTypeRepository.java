package com.data.repository;

import com.data.entity.ViewType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ViewTypeRepository
        extends JpaRepository<ViewType, Long> {

    Optional<ViewType> findByViewName(String viewName);
}