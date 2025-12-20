package com.trackback.service;

import com.trackback.dto.ItemDto;
import com.trackback.dto.UserDto;
import com.trackback.entity.Organization;
import com.trackback.entity.User;
import com.trackback.exception.ResourceNotFoundException;
import com.trackback.repository.ItemRepository;
import com.trackback.repository.MatchRepository;
import com.trackback.repository.OrganizationRepository;
import com.trackback.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private OrganizationRepository organizationRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private ItemService itemService;

    @Transactional(readOnly = true)
    public Map<String, Object> getSystemStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // User statistics
        List<UserDto> users = userService.getAllUsers();
        stats.put("totalUsers", users.size());
        stats.put("adminUsers", users.stream().filter(u -> "ADMIN".equals(u.getRole())).count());
        stats.put("organizationUsers", users.stream().filter(u -> "ORGANIZATION".equals(u.getRole())).count());
        
        // Item statistics
        List<ItemDto> items = itemService.getAllItems();
        stats.put("totalItems", items.size());
        stats.put("lostItems", items.stream().filter(i -> "LOST".equals(i.getType())).count());
        stats.put("foundItems", items.stream().filter(i -> "FOUND".equals(i.getType())).count());
        stats.put("activeItems", items.stream().filter(i -> "ACTIVE".equals(i.getStatus())).count());
        stats.put("resolvedItems", items.stream().filter(i -> "RESOLVED".equals(i.getStatus())).count());
        
        // Organization statistics
        List<Organization> organizations = organizationRepository.findAll();
        stats.put("totalOrganizations", organizations.size());
        stats.put("verifiedOrganizations", organizations.stream().filter(Organization::getIsVerified).count());
        
        return stats;
    }

    @Transactional(readOnly = true)
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers();
    }

    @Transactional(readOnly = true)
    public List<ItemDto> getAllItems() {
        return itemService.getAllItems();
    }

    public void deleteItem(Long itemId) {
        if (!itemRepository.existsById(itemId)) {
            throw new ResourceNotFoundException("Item not found");
        }
        itemRepository.deleteById(itemId);
    }

    public ItemDto updateItemStatus(Long itemId, String status) {
        return itemService.updateItemStatus(itemId, status, null); // Admin can update any item
    }

    @Transactional(readOnly = true)
    public List<Organization> getAllOrganizations() {
        return organizationRepository.findAll();
    }

    public Organization createOrganization(Organization organization) {
        if (organizationRepository.existsByContactEmail(organization.getContactEmail())) {
            throw new RuntimeException("Organization with this email already exists");
        }
        return organizationRepository.save(organization);
    }

    public Organization verifyOrganization(Long organizationId) {
        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new ResourceNotFoundException("Organization not found"));
        
        organization.setIsVerified(true);
        return organizationRepository.save(organization);
    }

    public void deleteOrganization(Long organizationId) {
        if (!organizationRepository.existsById(organizationId)) {
            throw new ResourceNotFoundException("Organization not found");
        }
        organizationRepository.deleteById(organizationId);
    }
}