package com.dacarmod.marketboard.service;

import com.dacarmod.marketboard.client.XivApiClient;
import com.dacarmod.marketboard.dto.ItemSearchResult;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final XivApiClient xivApiClient;

    public ItemService(XivApiClient xivApiClient) {
        this.xivApiClient = xivApiClient;
    }

    public List<ItemSearchResult> searchItems(String query) {
        return xivApiClient.searchItems(query);
    }
}