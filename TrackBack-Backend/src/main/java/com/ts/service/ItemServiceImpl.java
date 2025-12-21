package com.ts.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ts.dto.item.ItemCreateRequestDto;
import com.ts.dto.item.ItemResponseDto;
import com.ts.entity.Item;
import com.ts.entity.Item.ItemStatus;
import com.ts.entity.Item.ItemType;
import com.ts.entity.User;
import com.ts.repository.ItemRepository;
import com.ts.service.ItemService;

import lombok.RequiredArgsConstructor;

/**
 * ItemServiceImpl
 * Implements business logic for Item domain
 */
@Service
@RequiredArgsConstructor
@Transactional
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    /* =========================
       CREATE ITEM
       ========================= */
    @Override
    public ItemResponseDto createItem(ItemCreateRequestDto request) {

        User loggedInUser = getCurrentUser();

        Item item = Item.builder()
                .itemType(request.getItemType())
                .title(request.getTitle())
                .description(request.getDescription())
                .category(request.getCategory())
                .location(request.getLocation())
                .incidentDate(request.getIncidentDate())
                .user(loggedInUser)
                .build();

        Item savedItem = itemRepository.save(item);
        return mapToResponse(savedItem);
    }

    /* =========================
       PUBLIC FOUND ITEMS
       ========================= */
    @Override
    @Transactional(readOnly = true)
    public List<ItemResponseDto> getPublicFoundItems() {

        return itemRepository
                .findByStatusAndItemType(ItemStatus.ACTIVE, ItemType.FOUND)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /* =========================
       MY ITEMS
       ========================= */
    @Override
    @Transactional(readOnly = true)
    public List<ItemResponseDto> getMyItems() {

        User loggedInUser = getCurrentUser();

        return itemRepository
                .findByUser(loggedInUser)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /* =========================
       HELPER METHODS
       ========================= */

    /**
     * Extract logged-in user from Spring Security context
     */
    private User getCurrentUser() {
        return (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
    }

    /**
     * Entity → DTO mapper
     */
    private ItemResponseDto mapToResponse(Item item) {

        return ItemResponseDto.builder()
                .id(item.getId())
                .itemType(item.getItemType())
                .status(item.getStatus())
                .title(item.getTitle())
                .description(item.getDescription())
                .category(item.getCategory())
                .location(item.getLocation())
                .incidentDate(item.getIncidentDate())
                .createdAt(item.getCreatedAt())
                .userId(item.getUser().getId())
                .ownerName(item.getUser().getFullName())
                .build();
    }
}
