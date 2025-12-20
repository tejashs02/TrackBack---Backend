package com.trackback.repository;

import com.trackback.entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, Long> {
    
    List<Organization> findByIsVerified(Boolean isVerified);
    
    List<Organization> findByType(Organization.OrganizationType type);
    
    boolean existsByContactEmail(String contactEmail);
}