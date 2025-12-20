package com.trackback.repository;

import com.trackback.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {
    
    List<Match> findByLostItemId(Long lostItemId);
    
    List<Match> findByFoundItemId(Long foundItemId);
    
    List<Match> findByStatus(Match.MatchStatus status);
    
    @Query("SELECT m FROM Match m WHERE " +
           "m.lostItemId IN (SELECT i.id FROM Item i WHERE i.userId = :userId) OR " +
           "m.foundItemId IN (SELECT i.id FROM Item i WHERE i.userId = :userId)")
    List<Match> findByUserId(@Param("userId") Long userId);
    
    boolean existsByLostItemIdAndFoundItemId(Long lostItemId, Long foundItemId);
}