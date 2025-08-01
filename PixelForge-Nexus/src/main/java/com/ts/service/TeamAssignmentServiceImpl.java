package com.ts.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ts.entity.Project;
import com.ts.entity.TeamAssignment;
import com.ts.entity.User;
import com.ts.entity.Role;
import com.ts.repository.IProjectRepository;
import com.ts.repository.ITeamAssignmentRepository;
import com.ts.repository.IUserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TeamAssignmentServiceImpl implements ITeamAssignmentService {

    private final IUserRepository userRepository;
    private final IProjectRepository projectRepository;
    private final ITeamAssignmentRepository teamAssignmentRepository;

    @Override
    public TeamAssignment assignDeveloper(Long projectId, Long developerId) {
        Project project = projectRepository.findById(projectId)
            .orElseThrow(() -> new RuntimeException("Project not found"));

        User developer = userRepository.findById(developerId)
            .orElseThrow(() -> new RuntimeException("User not found"));

        // ✅ Check if user is actually a DEVELOPER
        if (!developer.getRole().equals(Role.DEVELOPER)) {
            throw new RuntimeException("Only users with DEVELOPER role can be assigned to projects");
        }

        TeamAssignment assignment = new TeamAssignment();
        assignment.setProject(project);
        assignment.setDeveloper(developer);

        return teamAssignmentRepository.save(assignment);
    }

    @Override
    public List<Project> getProjectsByDeveloper(String username) {
        User dev = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("Developer not found"));

        List<TeamAssignment> assignments = teamAssignmentRepository.findByDeveloper(dev);

        return assignments.stream()
                .map(TeamAssignment::getProject)
                .toList();
    }
}
