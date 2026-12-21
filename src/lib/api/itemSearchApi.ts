import { API_URL } from "$lib/config/constants";

export interface ItemSearchResult {

    id: number;

    name: string;

}

export async function searchItems(searchTerm: string):Promise<ItemSearchResult[]> {

    const response = await fetch(

        `${API_URL}/api/items/search?query=${encodeURIComponent(searchTerm)}`

    );

    if (!response.ok) {

        throw new Error("Failed to search items");

    }

    return response.json();

}