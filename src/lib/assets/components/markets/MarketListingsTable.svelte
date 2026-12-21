<script lang=ts>
    import type { MarketListing } from '$lib/types/market';

    interface Props {
        listings: MarketListing[];
    }

    let { listings }:Props = $props();
</script>

<div>
    <h2 class="mb-3 font-bold text-stone-800">
        Price Listings
    </h2>

    <div class="divide-y divide-stone-200">
        {#each listings as listing}
            <div class="grid grid-cols-4 gap-3 py-3">
                <p>{listing.quality}</p>
                <p>{listing.price.toLocaleString()} gil</p>
                <p>{listing.quantity}</p>
                <p>{listing.total.toLocaleString()} gil</p>
            </div>
        {/each}
    </div>
</div>