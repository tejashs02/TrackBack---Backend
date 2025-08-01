package com.ts.service;

import java.util.List;

import com.ts.entity.Project;
import com.ts.entity.User;

public interface IProjectService {
	Project addProject(Project project);
    List<Project> getAllProjects();
    Project markAsComplete(Long id);
    void deleteProject(Long projectId, User currentUser);
    List<Project> getProjectsCreatedBy(String username);



}
