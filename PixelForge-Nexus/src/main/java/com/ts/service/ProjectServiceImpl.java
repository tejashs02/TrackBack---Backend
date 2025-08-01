package com.ts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ts.entity.Project;
import com.ts.entity.Role;
import com.ts.entity.User;
import com.ts.repository.IProjectRepository;
import com.ts.repository.IUserRepository;

@Service
public class ProjectServiceImpl implements IProjectService {

    @Autowired
    private IProjectRepository projectRepository;

    @Autowired
    private IUserRepository userRepository; // ✅ Needed to fetch User from username

    @Override
    public Project addProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findByCompletedFalse();
    }

    @Override
    public Project markAsComplete(Long id) {
        Project project = projectRepository.findById(id).orElseThrow();
        project.setCompleted(true);
        return projectRepository.save(project);
    }

    @Override
    public void deleteProject(Long projectId, User currentUser) {
        if (currentUser.getRole() != Role.ADMIN) {
            throw new RuntimeException("Only admins can delete projects");
        }
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        projectRepository.delete(project);
    }

    @Override
    public List<Project> getProjectsCreatedBy(String username) {
        User lead = userRepository.findByUsername(username)
                      .orElseThrow(() -> new RuntimeException("User not found"));
        return projectRepository.findByCreatedBy(lead);
    }



    // ✅ New method to fetch lead's own projects
    

}
