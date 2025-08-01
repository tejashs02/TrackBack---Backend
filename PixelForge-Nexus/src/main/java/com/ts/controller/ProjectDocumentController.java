package com.ts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ts.entity.*;
import com.ts.service.IProjectDocumentService;
import com.ts.service.IUserService;

@RestController
@RequestMapping("/api/documents")
public class ProjectDocumentController {

	@Autowired
    private  IProjectDocumentService docService;
	@Autowired
    private IUserService userService;
	
    // ✅ Upload Document API
	@PostMapping("/upload")
	public ResponseEntity<ProjectDocument> uploadFile(
	        @RequestParam Long projectId,
	        @RequestParam MultipartFile file,
	        java.security.Principal principal) {

	    // 🔐 Get current user from session
	    String username = principal.getName();
	    User currentUser = userService.findByUsername(username);

	    ProjectDocument uploaded = docService.uploadDocument(projectId, file, currentUser);
	    return ResponseEntity.ok(uploaded);
	}


    // ✅ Download Document API
    @GetMapping("/download/{fileName}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String fileName) {
        Resource resource = docService.downloadDocument(fileName);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .body(resource);
    }

    // ✅ List documents by project
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<ProjectDocument>> getByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(docService.getDocumentsByProject(projectId));
    }
}
