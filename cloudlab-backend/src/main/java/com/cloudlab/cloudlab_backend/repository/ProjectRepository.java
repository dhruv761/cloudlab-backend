package com.cloudlab.cloudlab_backend.repository;

import com.cloudlab.cloudlab_backend.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository
        extends JpaRepository<Project, Long> {
}