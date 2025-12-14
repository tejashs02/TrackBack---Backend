package com.ts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ts.entity.Item;
import com.ts.entity.Item.ItemType;

public interface ItemRepository extends JpaRepository<Item, Long> {

    /* Fetch active & unresolved items */
    List<Item> findByActiveTrueAndResolvedFalse();

    /* Fetch items by type (LOST / FOUND) */
    List<Item> findByItemTypeAndActiveTrue(ItemType itemType);

    /* User-specific items */
    List<Item> findByUserId(Long userId);

    /* Used for admin / org review */
    List<Item> findByResolvedFalseAndActiveTrue();

    /* Security: prevent duplicate spam */
    boolean existsByTitleAndUserIdAndResolvedFalse(String title, Long userId);
}
