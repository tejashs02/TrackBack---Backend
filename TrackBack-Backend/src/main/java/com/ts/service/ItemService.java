package com.ts.service;

import java.util.List;

import com.ts.entity.Item;
import com.ts.entity.Item.ItemType;

public interface ItemService {

    /* Register LOST or FOUND item */
    Item createItem(Item item, Long userId);

    /* Fetch item by id with security checks */
    Item getItemById(Long itemId);

    /* Logged-in user's items */
    List<Item> getItemsByUser(Long userId);

    /* Public listings (filtered & safe) */
    List<Item> getActiveItemsByType(ItemType itemType);

    /* Admin / ORG review queue */
    List<Item> getUnresolvedItems();

    /* Soft delete (owner / admin only) */
    void deactivateItem(Long itemId, Long requesterId);

    /* Mark item resolved after claim approval */
    void markItemResolved(Long itemId);
}
