<script lang="ts">
    import type { ItemSearchResult } from '$lib/api/itemSearchApi';

    interface Props {
        itemSearch: string;
        itemResults: ItemSearchResult[];
        searchingItems: boolean;
        onSearch: () => Promise<void>;
        onSelect: (item: ItemSearchResult) => void;
    }

    let {
        itemSearch = $bindable(),
        itemResults,
        searchingItems,
        onSearch,
        onSelect
    }: Props = $props();
</script>

<div class="flex gap-2">
    <input
        type="text"
        bind:value={itemSearch}
        placeholder="Search for an item..."
        aria-label="Search for an item"
        class="w-full rounded-md border px-4 py-2"
    />

    <button
        type="button"
        onclick={onSearch}
        class="rounded-md bg-blue-600 px-4 py-2 text-white"
    >
        Search
    </button>
</div>