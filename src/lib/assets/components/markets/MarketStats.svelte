<script lang=ts>
    interface Props {
        lowestPrice: number;
        totalQuantity: number;
        hqCount: number;
    }

    let {
        lowestPrice,
        totalQuantity,
        hqCount
    }: Props = $props();
</script>

<div class="grid gap-3 md:grid-cols-3">
    <div class="rounded-xl bg-stone-100 p-4">
        <p class="text-sm text-stone-600">Lowest Price</p>
        <p class="text-2xl font-bold">
            {lowestPrice.toLocaleString()} gil
        </p>
    </div>

    <div class="rounded-xl bg-stone-100 p-4">
        <p class="text-sm text-stone-600">Total Quantity</p>
        <p class="text-2xl font-bold">
            {totalQuantity.toLocaleString()}
        </p>
    </div>

    <div class="rounded-xl bg-stone-100 p-4">
        <p class="text-sm text-stone-600">Total High Quality</p>
        <p class="text-2xl font-bold">
            {hqCount.toLocaleString()}
        </p>
    </div>
</div>