package com.ts.service;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ts.entity.Project;
import com.ts.entity.ProjectDocument;
import com.ts.entity.Role;
import com.ts.entity.User;
import com.ts.repository.IProjectDocumentRepository;
import com.ts.repository.IProjectRepository;

@Service
public class ProjectDocumentServiceImpl implements IProjectDocumentService {

    @Autowired
    private IProjectRepository projectRepository;

    @Autowired
    private IProjectDocumentRepository docRepo;

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    public ProjectDocument uploadDocument(Long projectId, MultipartFile file, User currentUser) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        if (currentUser.getRole() == Role.PROJECT_LEAD) {
            if (project.getLead() == null || !project.getLead().getId().equals(currentUser.getId())) {
                throw new RuntimeException("Leads can upload documents only to their assigned projects");
            }
        }

        try {
            String fileName = file.getOriginalFilename();
            Path filePath = Paths.get(uploadDir, fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            ProjectDocument doc = new ProjectDocument();
            doc.setFileName(fileName);
            doc.setFilePath(filePath.toString());
            doc.setProject(project);
            doc.setUploadedBy(currentUser);

            return docRepo.save(doc);
        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }
    }

    @Override
    public Resource downloadDocument(String fileName) {
        try {
            Path filePath = Paths.get(uploadDir).resolve(fileName).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (!resource.exists()) throw new RuntimeException("File not found: " + fileName);

            return resource;
        } catch (Exception e) {
            throw new RuntimeException("Download failed", e);
        }
    }

    @Override
    public List<ProjectDocument> getDocumentsByProject(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        return docRepo.findByProject(project);
    }
}
