package com.ts.service;

import com.ts.entity.ProjectDocument;
import com.ts.entity.User;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IProjectDocumentService {

    // ✅ Add currentUser parameter for role check
    ProjectDocument uploadDocument(Long projectId, MultipartFile file, User currentUser);

    Resource downloadDocument(String fileName);

    List<ProjectDocument> getDocumentsByProject(Long projectId);
}
