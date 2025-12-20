package com.trackback.service;

import com.trackback.dto.ItemDto;
import com.trackback.dto.MatchDto;
import com.trackback.entity.Item;
import com.trackback.entity.Match;
import com.trackback.exception.ResourceNotFoundException;
import com.trackback.repository.ItemRepository;
import com.trackback.repository.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MatchService {

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private ItemService itemService;

    public List<MatchDto> findPotentialMatches(Long itemId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));
        
        // Get opposite type items
        Item.ItemType oppositeType = item.getType() == Item.ItemType.LOST ? Item.ItemType.FOUND : Item.ItemType.LOST;
        List<Item> candidateItems = itemRepository.findByType(oppositeType);
        
        return candidateItems.stream()
                .filter(candidate -> !matchRepository.existsByLostItemIdAndFoundItemId(
                        item.getType() == Item.ItemType.LOST ? itemId : candidate.getId(),
                        item.getType() == Item.ItemType.FOUND ? itemId : candidate.getId()))
                .map(candidate -> {
                    BigDecimal similarity = calculateSimilarity(item, candidate);
                    if (similarity.compareTo(BigDecimal.valueOf(60)) >= 0) { // 60% threshold
                        Long lostItemId = item.getType() == Item.ItemType.LOST ? itemId : candidate.getId();
                        Long foundItemId = item.getType() == Item.ItemType.FOUND ? itemId : candidate.getId();
                        
                        Match match = new Match(lostItemId, foundItemId, foundItemId, similarity, null, foundItemId, null, null);
                        Match savedMatch = matchRepository.save(match);
                        return convertToDto(savedMatch);
                    }
                    return null;
                })
                .filter(match -> match != null)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<MatchDto> getUserMatches(Long userId) {
        List<Match> matches = matchRepository.findByUserId(userId);
        return matches.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public MatchDto confirmMatch(Long matchId, Long userId) {
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new ResourceNotFoundException("Match not found"));
        
        match.setStatus(Match.MatchStatus.CONFIRMED);
        match.setVerifiedBy(userId);
        
        // Update item statuses
        Item lostItem = itemRepository.findById(match.getLostItemId()).orElse(null);
        Item foundItem = itemRepository.findById(match.getFoundItemId()).orElse(null);
        
        if (lostItem != null) {
            lostItem.setStatus(Item.ItemStatus.MATCHED);
            itemRepository.save(lostItem);
        }
        if (foundItem != null) {
            foundItem.setStatus(Item.ItemStatus.MATCHED);
            itemRepository.save(foundItem);
        }
        
        Match savedMatch = matchRepository.save(match);
        return convertToDto(savedMatch);
    }

    public MatchDto rejectMatch(Long matchId, Long userId) {
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new ResourceNotFoundException("Match not found"));
        
        match.setStatus(Match.MatchStatus.REJECTED);
        match.setVerifiedBy(userId);
        
        Match savedMatch = matchRepository.save(match);
        return convertToDto(savedMatch);
    }

    @Transactional(readOnly = true)
    public List<MatchDto> getAllMatches() {
        List<Match> matches = matchRepository.findAll();
        return matches.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    private BigDecimal calculateSimilarity(Item item1, Item item2) {
        double totalScore = 0.0;

        // Category similarity (30% weight)
        if (item1.getCategory() != null && item2.getCategory() != null && 
            item1.getCategory().equalsIgnoreCase(item2.getCategory())) {
            totalScore += 30;
        }

        // Location similarity (25% weight)
        if (item1.getLocation() != null && item2.getLocation() != null) {
            String[] words1 = item1.getLocation().toLowerCase().split("\\s+");
            String[] words2 = item2.getLocation().toLowerCase().split("\\s+");
            
            int commonWords = 0;
            for (String word1 : words1) {
                for (String word2 : words2) {
                    if (word1.equals(word2)) {
                        commonWords++;
                        break;
                    }
                }
            }
            
            double locationScore = (double) commonWords / Math.max(words1.length, words2.length);
            totalScore += locationScore * 25;
        }

        // Time proximity (20% weight)
        if (item1.getDateLostFound() != null && item2.getDateLostFound() != null) {
            long hoursDiff = Math.abs(ChronoUnit.HOURS.between(item1.getDateLostFound(), item2.getDateLostFound()));
            
            double timeScore = 0;
            if (hoursDiff <= 2) timeScore = 1.0;
            else if (hoursDiff <= 6) timeScore = 0.8;
            else if (hoursDiff <= 24) timeScore = 0.6;
            else if (hoursDiff <= 72) timeScore = 0.4;
            else if (hoursDiff <= 168) timeScore = 0.2;
            
            totalScore += timeScore * 20;
        }

        // Description similarity (15% weight)
        if (item1.getDescription() != null && item2.getDescription() != null) {
            String[] words1 = item1.getDescription().toLowerCase().split("\\s+");
            String[] words2 = item2.getDescription().toLowerCase().split("\\s+");
            
            int commonWords = 0;
            for (String word1 : words1) {
                for (String word2 : words2) {
                    if (word1.equals(word2) && word1.length() > 3) {
                        commonWords++;
                        break;
                    }
                }
            }
            
            double descScore = (double) commonWords / Math.max(words1.length, words2.length);
            totalScore += descScore * 15;
        }

        // Tags similarity (10% weight)
        if (item1.getTags() != null && item2.getTags() != null && 
            !item1.getTags().isEmpty() && !item2.getTags().isEmpty()) {
            long commonTags = item1.getTags().stream()
                    .filter(tag -> item2.getTags().contains(tag))
                    .count();
            
            double tagsScore = (double) commonTags / Math.max(item1.getTags().size(), item2.getTags().size());
            totalScore += tagsScore * 10;
        }

        return BigDecimal.valueOf(totalScore).setScale(2, RoundingMode.HALF_UP);
    }

    private MatchDto convertToDto(Match match) {
        MatchDto dto = new MatchDto();
        dto.setId(match.getId());
        dto.setLostItemId(match.getLostItemId());
        dto.setFoundItemId(match.getFoundItemId());
        dto.setSimilarityScore(match.getSimilarityScore());
        dto.setStatus(match.getStatus().name());
        dto.setVerifiedBy(match.getVerifiedBy());
        dto.setCreatedAt(match.getCreatedAt());
        dto.setUpdatedAt(match.getUpdatedAt());
        
        // Load item details
        try {
            dto.setLostItem(itemService.getItemById(match.getLostItemId()));
            dto.setFoundItem(itemService.getItemById(match.getFoundItemId()));
        } catch (Exception e) {
            // Handle case where items might be deleted
        }
        
        return dto;
    }
}