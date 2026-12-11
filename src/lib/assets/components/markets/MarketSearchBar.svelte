<script lang="ts">
    let searchTerm = $state("");

    function handleSearch(): void {
        console.log(searchTerm);
    }
</script>

<div class="flex gap-2">
    <input
        type="text"
        bind:value={searchTerm}
        placeholder="Search for an item..."
        aria-label="Search for an item"
        class="w-full rounded-md border px-4 py-2"
    />

    <button
        type="button"
        onclick={handleSearch}
        class="rounded-md bg-blue-600 px-4 py-2 text-white"
    >
        Search
    </button>
</div>