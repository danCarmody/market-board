package com.dacarmod.marketboard.controller;

import com.dacarmod.marketboard.dto.ItemSearchResult;
import com.dacarmod.marketboard.service.ItemService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/search")
    public List<ItemSearchResult> searchItems(
            @RequestParam String query
    ) {
        return itemService.searchItems(query);
    }
}