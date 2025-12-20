package com.trackback.service;

import com.trackback.dto.ItemDto;
import com.trackback.entity.Item;
import com.trackback.exception.ResourceNotFoundException;
import com.trackback.exception.BusinessLogicException;
import com.trackback.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public ItemDto createItem(ItemDto itemDto) {
        Item item = convertToEntity(itemDto);
        Item savedItem = itemRepository.save(item);
        return convertToDto(savedItem);
    }

    @Transactional(readOnly = true)
    public ItemDto getItemById(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));
        return convertToDto(item);
    }

    @Transactional(readOnly = true)
    public List<ItemDto> getItemsByUserId(Long userId) {
        List<Item> items = itemRepository.findByUserId(userId);
        return items.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<ItemDto> searchItems(String query, String type, String category, String location, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Item.ItemType itemType = type != null ? Item.ItemType.valueOf(type.toUpperCase()) : null;
        
        Page<Item> items = itemRepository.searchItems(query, itemType, category, location, pageable);
        return items.map(this::convertToDto);
    }

    @Transactional(readOnly = true)
    public List<ItemDto> getNearbyItems(double longitude, double latitude, double radiusInMeters) {
        double radiusKm = radiusInMeters / 1000.0;
        List<Item> items = itemRepository.findNearbyItems(latitude, longitude, radiusKm);
        return items.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public ItemDto updateItem(Long id, ItemDto itemDto, Long userId) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));

        // Check ownership
        if (!item.getUserId().equals(userId)) {
            throw new BusinessLogicException("You can only update your own items");
        }

        // Update fields
        item.setTitle(itemDto.getTitle());
        item.setDescription(itemDto.getDescription());
        item.setCategory(itemDto.getCategory());
        item.setLocation(itemDto.getLocation());
        item.setDateLostFound(itemDto.getDateLostFound());
        item.setImages(itemDto.getImages());
        item.setContactEmail(itemDto.getContactEmail());
        item.setContactPhone(itemDto.getContactPhone());
        if (itemDto.getPreferredContact() != null) {
            item.setPreferredContact(Item.ContactMethod.valueOf(itemDto.getPreferredContact().toUpperCase()));
        }
        item.setReward(itemDto.getReward());
        item.setTags(itemDto.getTags());
        item.setLatitude(itemDto.getLatitude());
        item.setLongitude(itemDto.getLongitude());

        Item updatedItem = itemRepository.save(item);
        return convertToDto(updatedItem);
    }

    public ItemDto updateItemStatus(Long id, String status, Long userId) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));

        // Check ownership
        if (!item.getUserId().equals(userId)) {
            throw new BusinessLogicException("You can only update your own items");
        }

        item.setStatus(Item.ItemStatus.valueOf(status.toUpperCase()));
        Item updatedItem = itemRepository.save(item);
        return convertToDto(updatedItem);
    }

    public void deleteItem(Long id, Long userId) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));

        // Check ownership
        if (!item.getUserId().equals(userId)) {
            throw new BusinessLogicException("You can only delete your own items");
        }

        itemRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<ItemDto> getAllItems() {
        List<Item> items = itemRepository.findAll();
        return items.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    private Item convertToEntity(ItemDto dto) {
        Item item = new Item();
        item.setUserId(dto.getUserId());
        item.setType(Item.ItemType.valueOf(dto.getType().toUpperCase()));
        item.setTitle(dto.getTitle());
        item.setDescription(dto.getDescription());
        item.setCategory(dto.getCategory());
        item.setLocation(dto.getLocation());
        item.setDateLostFound(dto.getDateLostFound());
        item.setImages(dto.getImages());
        item.setContactEmail(dto.getContactEmail());
        item.setContactPhone(dto.getContactPhone());
        if (dto.getPreferredContact() != null) {
            item.setPreferredContact(Item.ContactMethod.valueOf(dto.getPreferredContact().toUpperCase()));
        }
        item.setReward(dto.getReward());
        item.setTags(dto.getTags());
        item.setOrganizationId(dto.getOrganizationId());
        item.setLatitude(dto.getLatitude());
        item.setLongitude(dto.getLongitude());
        return item;
    }

    private ItemDto convertToDto(Item item) {
        ItemDto dto = new ItemDto();
        dto.setId(item.getId());
        dto.setUserId(item.getUserId());
        dto.setType(item.getType().name());
        dto.setTitle(item.getTitle());
        dto.setDescription(item.getDescription());
        dto.setCategory(item.getCategory());
        dto.setLocation(item.getLocation());
        dto.setDateLostFound(item.getDateLostFound());
        dto.setDateReported(item.getDateReported());
        dto.setImages(item.getImages());
        dto.setStatus(item.getStatus().name());
        dto.setContactEmail(item.getContactEmail());
        dto.setContactPhone(item.getContactPhone());
        dto.setPreferredContact(item.getPreferredContact().name());
        dto.setReward(item.getReward());
        dto.setTags(item.getTags());
        dto.setOrganizationId(item.getOrganizationId());
        dto.setUpdatedAt(item.getUpdatedAt());
        dto.setLatitude(item.getLatitude());
        dto.setLongitude(item.getLongitude());
        return dto;
    }
}