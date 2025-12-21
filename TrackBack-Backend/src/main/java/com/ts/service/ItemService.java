package com.ts.service;

import java.util.List;

import com.ts.dto.item.ItemCreateRequestDto;
import com.ts.dto.item.ItemResponseDto;

/**
 * ItemService
 * Business contract for Item domain
 */
public interface ItemService {

    /**
     * Create a LOST or FOUND item
     * Logged-in user taken from SecurityContext
     */
    ItemResponseDto createItem(ItemCreateRequestDto request);

    /**
     * Public listing of ACTIVE FOUND items
     */
    List<ItemResponseDto> getPublicFoundItems();

    /**
     * Logged-in user's own items
     */
    List<ItemResponseDto> getMyItems();
}
