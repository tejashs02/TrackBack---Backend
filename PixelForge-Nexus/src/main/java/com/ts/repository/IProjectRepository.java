package com.ts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ts.entity.Project;
import com.ts.entity.User;

public interface IProjectRepository extends JpaRepository<Project, Long> {
	

    List<Project> findByCompletedFalse();  // To get active projects
    List<Project> findByCreatedBy(User user);
    List<Project> findByLead(User lead);



}
