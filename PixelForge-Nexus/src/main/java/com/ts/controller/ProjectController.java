package com.ts.controller;

import java.security.Principal;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ts.entity.Project;
import com.ts.entity.Role;
import com.ts.entity.User;
import com.ts.repository.IProjectRepository;
import com.ts.service.IProjectService;
import com.ts.service.IUserService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private IProjectService projectService;

    @Autowired
    private IUserService userService;
    
    @Autowired
    private IProjectRepository projectRepository;  // 👈 Add this line


    // ✅ Add Project — now sets 'createdBy' to the logged-in user (lead or admin)
    @PostMapping("/add")
    public ResponseEntity<Project> addProject(@RequestBody Project project, Principal principal) {
        User creator = userService.findByUsername(principal.getName());

        // ✅ Always set both fields to the logged-in user (admin acts as lead too)
        project.setCreatedBy(creator);
        project.setLead(creator); // <- THIS LINE WAS MISSING EARLIER

        return ResponseEntity.ok(projectService.addProject(project));
    }

  /*  @PostMapping("/add")
   * 
    public ResponseEntity<Project> addProject(
            @RequestBody Project project,
            @RequestParam Long leadId,
            Principal principal) {
        
        User creator = userService.findByUsername(principal.getName());
        User lead = userService.findById(leadId);

        project.setCreatedBy(creator); // 👑 Admin
        project.setLead(lead);         // 👷 Assigned Lead

        return ResponseEntity.ok(projectService.addProject(project));
    }
*/





    // ✅ Get All Projects — for admin
    @GetMapping("/all")
    public ResponseEntity<List<Project>> getAll() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    // ✅ Mark Project as Completed — for admin
    @PutMapping("/{id}/complete")
    public ResponseEntity<Project> markAsComplete(@PathVariable Long id) {
        return ResponseEntity.ok(projectService.markAsComplete(id));
    }

    // ✅ Delete Project — admin only, verified using principal
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable Long id, Principal principal) {
        User currentUser = userService.findByUsername(principal.getName());
        projectService.deleteProject(id, currentUser);
        return ResponseEntity.ok("Project deleted successfully");
    }

    // ✅ Get Projects created by current user (for Project Leads)
    @GetMapping("/my-projects")
    public List<Project> getProjectsVisibleToLead(Principal principal) {
        User lead = userService.findByUsername(principal.getName());
        
        if (lead.getRole() == Role.PROJECT_LEAD) {
            return projectRepository.findAll(); // OR filter by incomplete etc.
        }
        return Collections.emptyList();
    }

}
