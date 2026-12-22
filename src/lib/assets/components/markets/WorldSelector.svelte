<script lang='ts'>
    interface Props {
        selectWorld: string;
    }

    let { selectWorld = $bindable() }:Props = $props();

</script>

<select class="rounded-xl border border-stone-300 px-4 py-3">
    <option>Aether</option>
    <option>Crystal</option>
    <option selected>Primal</option>
</select>

<select
    bind:value={selectWorld}
    class="rounded-xl border border-stone-300 px-4 py-3"
>
    <option>Gilgamesh</option>
    <option>Cactuar</option>
    <option selected>Leviathan</option>
</select>