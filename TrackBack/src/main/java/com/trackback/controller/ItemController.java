package com.trackback.controller;

import com.trackback.dto.ItemDto;
import com.trackback.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "*")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping
    public ResponseEntity<ItemDto> createItem(
            Authentication authentication,
            @Valid @RequestBody ItemDto itemDto) {
        Long userId = Long.valueOf(authentication.getName());
        itemDto.setUserId(userId);
        ItemDto createdItem = itemService.createItem(itemDto);
        return ResponseEntity.ok(createdItem);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemDto> getItemById(@PathVariable Long id) {
        ItemDto item = itemService.getItemById(id);
        return ResponseEntity.ok(item);
    }

    @GetMapping("/user")
    public ResponseEntity<List<ItemDto>> getUserItems(Authentication authentication) {
        Long userId = Long.valueOf(authentication.getName());
        List<ItemDto> items = itemService.getItemsByUserId(userId);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ItemDto>> searchItems(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String location,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ItemDto> items = itemService.searchItems(q, type, category, location, page, size);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/nearby")
    public ResponseEntity<List<ItemDto>> getNearbyItems(
            @RequestParam double longitude,
            @RequestParam double latitude,
            @RequestParam(defaultValue = "5000") double radius) {
        List<ItemDto> items = itemService.getNearbyItems(longitude, latitude, radius);
        return ResponseEntity.ok(items);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemDto> updateItem(
            @PathVariable Long id,
            @Valid @RequestBody ItemDto itemDto,
            Authentication authentication) {
        Long userId = Long.valueOf(authentication.getName());
        ItemDto updatedItem = itemService.updateItem(id, itemDto, userId);
        return ResponseEntity.ok(updatedItem);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ItemDto> updateItemStatus(
            @PathVariable Long id,
            @RequestParam String status,
            Authentication authentication) {
        Long userId = Long.valueOf(authentication.getName());
        ItemDto updatedItem = itemService.updateItemStatus(id, status, userId);
        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id, Authentication authentication) {
        Long userId = Long.valueOf(authentication.getName());
        itemService.deleteItem(id, userId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ItemDto>> getAllItems() {
        List<ItemDto> items = itemService.getAllItems();
        return ResponseEntity.ok(items);
    }
}