package com.ts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ts.entity.TeamAssignment;
import com.ts.entity.User;

public interface ITeamAssignmentRepository extends JpaRepository<TeamAssignment, Long> {
    List<TeamAssignment> findByDeveloper(User developer);
}
