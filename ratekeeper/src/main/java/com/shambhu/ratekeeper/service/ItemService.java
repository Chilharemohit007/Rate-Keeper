package com.shambhu.ratekeeper.service;

import com.shambhu.ratekeeper.domain.entity.Item;
import com.shambhu.ratekeeper.domain.repository.ItemRepository;
import com.shambhu.ratekeeper.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepo;
    public List<ItemDTO> list(){
        return itemRepo.findAll().stream().map(this::toDTO).toList();
    }

    @Transactional
    public ItemDTO create(ItemRequest req){
        Item item = Item.builder()
                .name(req.getName().trim())
                .unit(req.getUnit().trim())
                .category(req.getCategory())
                .brand(req.getBrand())
                .active(true)
                .build();
        return toDTO(itemRepo.save(item));
    }

    public Item getById(Long id){
        return itemRepo.findById(id).orElseThrow(
                () -> new NoSuchElementException("Item not found"));
    }

    @Transactional
    public ItemDTO update(Long id, ItemRequest req){
        Item i = getById(id);
        i.setName(req.getName());
        i.setUnit(req.getUnit());
        i.setCategory(req.getCategory());
        i.setBrand(req.getBrand());
        return toDTO(i);
    }

    @Transactional
    public void toggleActive(Long id, boolean active){
        Item i = getById(id); i.setActive(active);
    }

    private ItemDTO toDTO(Item i){
        return ItemDTO.builder()
                .id(i.getId()).name(i.getName()).unit(i.getUnit())
                .category(i.getCategory()).brand(i.getBrand())
                .active(i.isActive()).build();
    }
}
