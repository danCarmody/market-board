<script lang="ts">
    import {onMount} from 'svelte';
    import {getMarketListings} from '$lib/api/universalis';
    import {searchItems, type ItemSearchResult} from '$lib/api/itemSearchApi';
    import MarketSearchBar from './MarketSearchBar.svelte';
    import MarketStats from './MarketStats.svelte';
    import MarketListingsTable from './MarketListingsTable.svelte';
    
    import type { MarketListing} from '$lib/types/market';

    let listings = $state<MarketListing[]>([]);
    let selectWorld = $state('Balmung');
    let itemID = $state('2');
    let loading = $state(true);
    let error = $state('');
    let itemSearch = $state('');
    let itemResults = $state<ItemSearchResult[]>([]);
    let searchingItems = $state(false);

    let lowestPrice = $derived(listings.length > 0 ? Math.min(...listings.map(item => item.price)): 0);
    let totalQuantity = $derived(listings.reduce((sum, item) => sum + item.quantity, 0));
    let hqCount = $derived(listings.filter(item => item.quality === 'HQ').length);

    async function loadMarketData() {
        loading = true;
        error = '';
        
        console.log('Fetching market data...');
        try {
            const data = await getMarketListings(selectWorld, Number(itemID));
            console.log('Universalis Data', data);

            listings = data.listings.map((listing: any): MarketListing => ({
                quality: listing.hq ? 'HQ' : 'NQ',
                price: listing.pricePerUnit,
                quantity: listing.quantity,
                total: listing.total,
                updated: listing.lastReviewTime 
            }));

            console.log('listings', listings);
        } catch(err){
            console.error(err);
            error = 'Could not load market data.';
        }
        finally {
            console.log('Done loading');
            loading = false;
        }
    }

    async function searchItemByName(): Promise<void> {
        error = '';
        itemResults = [];

        if (!itemSearch.trim()) {
            return;
        }

        searchingItems = true;

        try {
            itemResults = await searchItems(itemSearch);
        } catch (err) {
            error = 'Could not search item.';
        } finally {
            searchingItems = false;
        }
    }

    async function selectItem(item: ItemSearchResult): Promise<void> {
        itemID = String(item.id);
        itemSearch = item.name;
        itemResults = [];

        await loadMarketData();
    }

    onMount(async () => {
        loadMarketData();
    });
</script>

<section class="max-w-4xl rounded-2xl border border-stone-200 bg-white shadow-sm">
    <header class="flex items-center justify-between border-b border-stone-200 p-5">
        <div>
            <p class="text-sm text-stone-500">Final Fantasy XIV</p>
            <h1 class="text-2xl font-bold text-stone-900">Market Board</h1>
        </div>

        <button class="rounded-lg border border-stone-300 px-3 py-2 text-sm">
            Refresh
        </button>
    </header>

    <div class="space-y-5 p-5">
        <div class="grid gap-3 md:grid-cols-3">
            <!--Replaced with api call, retireving dataceneters-->
            <select class="rounded-xl border border-stone-300 px-4 py-3">
                <option>Aether</option>
                <option>Crystal</option>
                <option>Primal</option>
            </select>

            <!--Replaced with api call, retireving that datacenters servers-->
            <select class="rounded-xl border border-stone-300 px-4 py-3">
                <option>Gilgamesh</option>
                <option>Cactuar</option>
                <option>Balmung</option>
            </select> 

            <MarketSearchBar 
                bind:itemSearch
                {itemResults}
                {searchingItems}
                onSearch={searchItemByName}
                onSelect={selectItem}
            />
        </div>
        

        <MarketStats 
            {lowestPrice}
            {totalQuantity}
            {hqCount}
        />
        
        <p>Debug loading: {loading ? 'true' : 'false'}</p>
        {#if loading}
            <p>loading market data</p>
        {:else if error}
            <p class="text-red-500">{error}</p>
        {:else}
            <MarketListingsTable {listings} />
        {/if}

    </div>
</section>