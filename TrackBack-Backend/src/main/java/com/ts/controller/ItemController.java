package com.ts.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ts.dto.item.ItemCreateRequestDto;
import com.ts.dto.item.ItemResponseDto;
import com.ts.service.ItemService;

import lombok.RequiredArgsConstructor;

/**
 * ItemController
 * Handles Item-related APIs
 */
@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    /* =========================
       CREATE ITEM (LOST / FOUND)
       ========================= */
    @PostMapping
    public ResponseEntity<ItemResponseDto> createItem(
            @RequestBody ItemCreateRequestDto request) {

        ItemResponseDto response = itemService.createItem(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /* =========================
       PUBLIC FOUND ITEMS
       ========================= */
    @GetMapping("/public/found")
    public ResponseEntity<List<ItemResponseDto>> getPublicFoundItems() {

        return ResponseEntity.ok(itemService.getPublicFoundItems());
    }

    /* =========================
       MY ITEMS (JWT required)
       ========================= */
    @GetMapping("/my")
    public ResponseEntity<List<ItemResponseDto>> getMyItems() {

        return ResponseEntity.ok(itemService.getMyItems());
    }
}
