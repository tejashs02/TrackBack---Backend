package com.trackback.controller;

import com.trackback.dto.ItemDto;
import com.trackback.dto.UserDto;
import com.trackback.entity.Organization;
import com.trackback.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getSystemStats() {
        Map<String, Object> stats = adminService.getSystemStats();
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> users = adminService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/items")
    public ResponseEntity<List<ItemDto>> getAllItems() {
        List<ItemDto> items = adminService.getAllItems();
        return ResponseEntity.ok(items);
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long itemId) {
        adminService.deleteItem(itemId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/items/{itemId}/status")
    public ResponseEntity<ItemDto> updateItemStatus(
            @PathVariable Long itemId,
            @RequestParam String status) {
        ItemDto updatedItem = adminService.updateItemStatus(itemId, status);
        return ResponseEntity.ok(updatedItem);
    }

    @GetMapping("/organizations")
    public ResponseEntity<List<Organization>> getAllOrganizations() {
        List<Organization> organizations = adminService.getAllOrganizations();
        return ResponseEntity.ok(organizations);
    }

    @PostMapping("/organizations")
    public ResponseEntity<Organization> createOrganization(@RequestBody Organization organization) {
        Organization createdOrganization = adminService.createOrganization(organization);
        return ResponseEntity.ok(createdOrganization);
    }

    @PutMapping("/organizations/{organizationId}/verify")
    public ResponseEntity<Organization> verifyOrganization(@PathVariable Long organizationId) {
        Organization verifiedOrganization = adminService.verifyOrganization(organizationId);
        return ResponseEntity.ok(verifiedOrganization);
    }

    @DeleteMapping("/organizations/{organizationId}")
    public ResponseEntity<Void> deleteOrganization(@PathVariable Long organizationId) {
        adminService.deleteOrganization(organizationId);
        return ResponseEntity.noContent().build();
    }
}