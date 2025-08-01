package com.ts.service;

import java.util.List;

import com.ts.entity.Project;
import com.ts.entity.TeamAssignment;

public interface ITeamAssignmentService {
	TeamAssignment assignDeveloper(Long projectId, Long developerId);
	List<Project> getProjectsByDeveloper(String username);

}
