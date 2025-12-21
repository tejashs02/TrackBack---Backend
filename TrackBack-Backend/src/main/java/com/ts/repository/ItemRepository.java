package com.ts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ts.entity.Item;
import com.ts.entity.Item.ItemStatus;
import com.ts.entity.Item.ItemType;
import com.ts.entity.User;

/**
 * ItemRepository
 * Handles DB operations for Item entity
 * Pure data-access layer (no business logic)
 */
@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    /**
     * PUBLIC ITEMS
     * Fetch items visible to everyone
     * Used mainly for FOUND items listing
     */
    List<Item> findByStatusAndItemType(
            ItemStatus status,
            ItemType itemType
    );

    /**
     * USER DASHBOARD
     * Fetch all items created by a specific user
     * (LOST + FOUND, any status)
     */
    List<Item> findByUser(User user);

    /**
     * USER DASHBOARD (FILTERED)
     * Fetch user's items by status
     * Example: ACTIVE / RESOLVED
     */
    List<Item> findByUserAndStatus(
            User user,
            ItemStatus status
    );

    /**
     * ADMIN / ORG VIEW
     * Fetch all items that are currently claimed
     * Used later for claim verification
     */
    List<Item> findByStatus(ItemStatus status);

    /**
     * SPAM PREVENTION
     * Prevent same user from creating duplicate ACTIVE items
     */
    boolean existsByTitleAndUserAndStatus(
            String title,
            User user,
            ItemStatus status
    );
}
