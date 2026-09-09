package com.dacarmod.marketboard.client;

import com.dacarmod.marketboard.dto.ItemSearchResult;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class XivApiClient {

    private final RestClient restClient;

    public XivApiClient() {
        this.restClient = RestClient.builder()
                .baseUrl("https://v2.xivapi.com")
                .build();
    }

    public List<ItemSearchResult> searchItems(String query) {

        XivApiSearchResponse response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/search")
                        .queryParam("sheets", "Item")
                        .queryParam("fields", "Name")
                        .queryParam("query", "Name~\"" + query + "\"")
                        .queryParam("limit", 10)
                        .build())
                .retrieve()
                .body(XivApiSearchResponse.class);

        if (response == null || response.results() == null) {
            return List.of();
        }

        return response.results()
                .stream()
                .map(result ->
                        new ItemSearchResult(
                                result.row_id(),
                                result.fields().Name()
                        )
                )
                .toList();
    }

    private record XivApiSearchResponse(
            List<XivApiResult> results
    ) {}

    private record XivApiResult(
            int row_id,
            XivApiFields fields
    ) {}

    private record XivApiFields(
            String Name
    ) {}
}