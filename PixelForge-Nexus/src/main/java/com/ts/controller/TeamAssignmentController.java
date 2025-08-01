package com.ts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ts.entity.Project;
import com.ts.service.ITeamAssignmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class TeamAssignmentController {

	@Autowired
    private  ITeamAssignmentService assignmentService;

    @PostMapping("/assign")
    public ResponseEntity<?> assignDeveloper(
            @RequestParam Long projectId,
            @RequestParam Long developerId) {
        return ResponseEntity.ok(assignmentService.assignDeveloper(projectId, developerId));
    }

    // ✅ FIXED to use Principal instead of PathVariable
    @GetMapping("/my-projects")
    public ResponseEntity<List<Project>> getAssignedProjects(java.security.Principal principal) {
        String username = principal.getName();
        return ResponseEntity.ok(assignmentService.getProjectsByDeveloper(username));
    }

}

