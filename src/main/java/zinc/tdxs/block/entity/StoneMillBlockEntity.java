package zinc.tdxs.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;
import zinc.tdxs.TraditionXiushui;
import zinc.tdxs.item.ModCrops;
import zinc.tdxs.item.ModMaterials;

public class StoneMillBlockEntity extends BlockEntity implements SidedInventory {
    public static final int SLOT_INPUT = 0;
    public static final int SLOT_OUTPUT = 1;
    private static final int[] INPUT_SLOTS = {SLOT_INPUT};
    private static final int[] OUTPUT_SLOTS = {SLOT_OUTPUT};
    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(2, ItemStack.EMPTY);

    public StoneMillBlockEntity(BlockPos pos, BlockState state) {
        super(TraditionXiushui.STONE_MILL_BLOCK_ENTITY, pos, state);
    }

    public ItemStack getInput() {
        return inventory.get(SLOT_INPUT);
    }

    public ItemStack getOutput() {
        return inventory.get(SLOT_OUTPUT);
    }

    public ItemStack takeOutput() {
        ItemStack result = inventory.get(SLOT_OUTPUT);
        inventory.set(SLOT_OUTPUT, ItemStack.EMPTY);
        markDirty();
        return result;
    }

    public void setInput(ItemStack input) {
        inventory.set(SLOT_INPUT, input);
        markDirty();
    }

    public ItemStack takeInput() {
        ItemStack result = inventory.get(SLOT_INPUT);
        inventory.set(SLOT_INPUT, ItemStack.EMPTY);
        markDirty();
        return result;
    }

    public void consumeOneInput() {
        inventory.get(SLOT_INPUT).decrement(1);
        markDirty();
    }

    public boolean canAcceptOutput(ItemStack output) {
        ItemStack current = inventory.get(SLOT_OUTPUT);
        return current.isEmpty() || (ItemStack.canCombine(current, output)
                && current.getCount() < current.getMaxCount());
    }

    public void addOutput(ItemStack output) {
        ItemStack current = inventory.get(SLOT_OUTPUT);
        if (current.isEmpty()) {
            inventory.set(SLOT_OUTPUT, output);
        } else {
            current.increment(output.getCount());
        }
        markDirty();
    }

    @Override public int size() { return inventory.size(); }
    @Override public boolean isEmpty() { return inventory.stream().allMatch(ItemStack::isEmpty); }
    @Override public ItemStack getStack(int slot) { return inventory.get(slot); }
    @Override public ItemStack removeStack(int slot, int amount) {
        ItemStack result = Inventories.splitStack(inventory, slot, amount);
        if (!result.isEmpty()) markDirty();
        return result;
    }
    @Override public ItemStack removeStack(int slot) {
        ItemStack result = Inventories.removeStack(inventory, slot);
        if (!result.isEmpty()) markDirty();
        return result;
    }
    @Override public void setStack(int slot, ItemStack stack) {
        inventory.set(slot, stack);
        if (stack.getCount() > getMaxCountPerStack()) stack.setCount(getMaxCountPerStack());
        markDirty();
    }
    @Override public boolean canPlayerUse(PlayerEntity player) { return pos.isWithinDistance(player.getBlockPos(), 8); }
    @Override public void clear() { inventory.clear(); markDirty(); }

    @Override
    public int[] getAvailableSlots(Direction side) {
        return side == Direction.DOWN ? OUTPUT_SLOTS : INPUT_SLOTS;
    }

    @Override
    public boolean canInsert(int slot, ItemStack stack, @Nullable Direction dir) {
        return slot == SLOT_INPUT && (stack.isOf(ModCrops.Sweet_Potato)
                || stack.isOf(Items.WHEAT) || stack.isOf(ModMaterials.PEANUT));
    }

    @Override
    public boolean canExtract(int slot, ItemStack stack, Direction dir) {
        return slot == SLOT_OUTPUT && dir == Direction.DOWN;
    }

    @Override
    protected void writeNbt(NbtCompound nbt) {
        super.writeNbt(nbt);
        Inventories.writeNbt(nbt, inventory);
    }

    @Override
    public void readNbt(NbtCompound nbt) {
        super.readNbt(nbt);
        Inventories.readNbt(nbt, inventory);
    }
}
