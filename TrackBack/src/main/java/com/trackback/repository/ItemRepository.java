package com.trackback.repository;

import com.trackback.entity.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    
    List<Item> findByUserId(Long userId);
    
    List<Item> findByType(Item.ItemType type);
    
    List<Item> findByStatus(Item.ItemStatus status);
    
    List<Item> findByCategory(String category);
    
    @Query("SELECT i FROM Item i WHERE " +
           "(:query IS NULL OR LOWER(i.title) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(i.description) LIKE LOWER(CONCAT('%', :query, '%'))) AND " +
           "(:type IS NULL OR i.type = :type) AND " +
           "(:category IS NULL OR i.category = :category) AND " +
           "(:location IS NULL OR LOWER(i.location) LIKE LOWER(CONCAT('%', :location, '%')))")
    Page<Item> searchItems(@Param("query") String query, 
                          @Param("type") Item.ItemType type,
                          @Param("category") String category,
                          @Param("location") String location,
                          Pageable pageable);
    
    @Query("SELECT i FROM Item i WHERE " +
           "i.latitude IS NOT NULL AND i.longitude IS NOT NULL AND " +
           "(6371 * acos(cos(radians(:latitude)) * cos(radians(i.latitude)) * " +
           "cos(radians(i.longitude) - radians(:longitude)) + " +
           "sin(radians(:latitude)) * sin(radians(i.latitude)))) <= :radiusKm")
    List<Item> findNearbyItems(@Param("latitude") double latitude, 
                              @Param("longitude") double longitude, 
                              @Param("radiusKm") double radiusKm);
    
    @Query("SELECT i FROM Item i WHERE i.dateLostFound >= :startDate")
    List<Item> findItemsLostFoundAfter(@Param("startDate") LocalDateTime startDate);
}