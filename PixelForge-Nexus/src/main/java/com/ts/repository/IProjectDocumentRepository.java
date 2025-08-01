package com.ts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ts.entity.Project;
import com.ts.entity.ProjectDocument;

public interface IProjectDocumentRepository extends JpaRepository<ProjectDocument, Long> {
	 List<ProjectDocument> findByProject(Project project);
}
