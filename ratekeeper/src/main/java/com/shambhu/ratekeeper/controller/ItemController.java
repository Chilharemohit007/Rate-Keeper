package com.shambhu.ratekeeper.controller;

import com.shambhu.ratekeeper.dto.ItemDTO;
import com.shambhu.ratekeeper.dto.ItemRequest;
import com.shambhu.ratekeeper.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @GetMapping
    public List<ItemDTO> list(){
        return itemService.list();
    }

    @PostMapping
    public ResponseEntity<ItemDTO> create(@RequestBody @Validated ItemRequest req){
        return ResponseEntity.ok(itemService.create(req));
    }

    @PutMapping("/{id}")
    public ItemDTO update(@PathVariable Long id, @RequestBody @Validated ItemRequest req){
        return itemService.update(id, req);
    }

    @PatchMapping("/{id}/active")
    public void toggle(@PathVariable Long id, @RequestParam boolean active){
        itemService.toggleActive(id, active);
    }
}

