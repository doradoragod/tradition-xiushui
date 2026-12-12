package zinc.tdxs.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;

import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import zinc.tdxs.TraditionXiushui;
import zinc.tdxs.block.BBlock.XiushuiRenBlock;
import zinc.tdxs.item.ModMaterials;
import zinc.tdxs.screen.XiushuiRenScreenHandler;

public class XiushuiRenBlockEntity extends BlockEntity implements NamedScreenHandlerFactory, SidedInventory {
    public static final int SLOT_SOYBEAN = 0;
    public static final int SLOT_WATER = 1;
    public static final int SLOT_SLIME = 2;
    public static final int SLOT_FUEL = 3;
    public static final int SLOT_OUTPUT = 4;
    public static final int INVENTORY_SIZE = 5;
    public static final int PROCESS_TIME = 400;
    public static final int WATER_BUCKET_MAX_USES = 16;
    private static final String WATER_BUCKET_USES_KEY = "XiushuiWaterUses";
    private static final int[] TOP_SLOTS = {SLOT_SOYBEAN, SLOT_WATER, SLOT_SLIME};
    private static final int[] SIDE_SLOTS = {SLOT_FUEL};
    private static final int[] BOTTOM_SLOTS = {SLOT_OUTPUT, SLOT_WATER, SLOT_FUEL};

    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(INVENTORY_SIZE, ItemStack.EMPTY);
    private int progress = 0;
    private int fuelBurnTime = 0;
    private int fuelTotalTime = 0;

    protected final PropertyDelegate propertyDelegate = new PropertyDelegate() {
        public int get(int index) {
            return switch (index) {
                case 0 -> progress;
                case 1 -> fuelBurnTime;
                case 2 -> fuelTotalTime;
                default -> 0;
            };
        }
        public void set(int index, int value) {
            switch (index) {
                case 0 -> progress = value;
                case 1 -> fuelBurnTime = value;
                case 2 -> fuelTotalTime = value;
            }
        }
        public int size() { return 3; }
    };

    public XiushuiRenBlockEntity(BlockPos pos, BlockState state) {
        super(TraditionXiushui.XIUSHUIREN_BLOCK_ENTITY, pos, state);
    }

    // Inventory methods
    public int size() { return INVENTORY_SIZE; }
    public boolean isEmpty() { return inventory.stream().allMatch(ItemStack::isEmpty); }
    public ItemStack getStack(int slot) { return inventory.get(slot); }
    public ItemStack removeStack(int slot, int amount) {
        ItemStack result = Inventories.splitStack(inventory, slot, amount);
        if (!result.isEmpty()) markDirty();
        return result;
    }
    public ItemStack removeStack(int slot) {
        ItemStack result = Inventories.removeStack(inventory, slot);
        if (!result.isEmpty()) markDirty();
        return result;
    }
    public void setStack(int slot, ItemStack stack) {
        inventory.set(slot, stack);
        if (stack.getCount() > getMaxCountPerStack()) {
            stack.setCount(getMaxCountPerStack());
        }
        markDirty();
    }
    public boolean canPlayerUse(PlayerEntity player) {
        return pos.isWithinDistance(player.getBlockPos(), 8);
    }
    public void clear() { inventory.clear(); }

    @Override
    public int[] getAvailableSlots(Direction side) {
        if (side == Direction.UP) return TOP_SLOTS;
        if (side == Direction.DOWN) return BOTTOM_SLOTS;
        return SIDE_SLOTS;
    }

    @Override
    public boolean canInsert(int slot, ItemStack stack, Direction dir) {
        return switch (slot) {
            case SLOT_SOYBEAN -> stack.isOf(ModMaterials.SOYBEAN);
            case SLOT_WATER -> stack.isOf(Items.WATER_BUCKET);
            case SLOT_SLIME -> stack.isOf(Items.SLIME_BALL);
            case SLOT_FUEL -> getFuelBurnTime(stack) > 0;
            default -> false;
        };
    }

    @Override
    public boolean canExtract(int slot, ItemStack stack, Direction dir) {
        if (dir != Direction.DOWN) return false;
        return slot == SLOT_OUTPUT
                || ((slot == SLOT_WATER || slot == SLOT_FUEL) && stack.isOf(Items.BUCKET));
    }

    public Text getDisplayName() {
        return Text.translatable("container.tradition-xiushui.xiushui_ren");
    }

    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new XiushuiRenScreenHandler(syncId, playerInventory, this, propertyDelegate);
    }

    protected void writeNbt(NbtCompound nbt) {
        super.writeNbt(nbt);
        Inventories.writeNbt(nbt, inventory);
        nbt.putInt("progress", progress);
        nbt.putInt("fuelBurnTime", fuelBurnTime);
        nbt.putInt("fuelTotalTime", fuelTotalTime);
    }

    public void readNbt(NbtCompound nbt) {
        super.readNbt(nbt);
        Inventories.readNbt(nbt, inventory);
        progress = nbt.getInt("progress");
        fuelBurnTime = nbt.getInt("fuelBurnTime");
        fuelTotalTime = nbt.getInt("fuelTotalTime");
    }

    public static void tick(World world, BlockPos pos, BlockState state, XiushuiRenBlockEntity be) {
        boolean dirty = false;

        if (be.fuelBurnTime > 0) be.fuelBurnTime--;

        boolean hasIngredients = be.inventory.get(SLOT_SOYBEAN).isOf(ModMaterials.SOYBEAN)
                && be.inventory.get(SLOT_WATER).isOf(Items.WATER_BUCKET)
                && be.inventory.get(SLOT_SLIME).isOf(Items.SLIME_BALL);

        boolean canOutput = be.inventory.get(SLOT_OUTPUT).isEmpty()
                || (be.inventory.get(SLOT_OUTPUT).isOf(ModMaterials.TOFU)
                    && be.inventory.get(SLOT_OUTPUT).getCount() <= be.inventory.get(SLOT_OUTPUT).getMaxCount() - 2);

        if (hasIngredients && canOutput) {
            if (be.fuelBurnTime <= 0) {
                ItemStack fuelStack = be.inventory.get(SLOT_FUEL);
                int burnTime = getFuelBurnTime(fuelStack);
                if (burnTime > 0) {
                    if (fuelStack.isOf(Items.LAVA_BUCKET)) {
                        be.inventory.set(SLOT_FUEL, new ItemStack(Items.BUCKET));
                    } else {
                        fuelStack.decrement(1);
                    }
                    be.fuelBurnTime = burnTime;
                    be.fuelTotalTime = burnTime;
                    dirty = true;
                }
            }
            if (be.fuelBurnTime > 0) {
                be.progress++;
                if (be.progress >= PROCESS_TIME) {
                    be.progress = 0;
                    be.inventory.get(SLOT_SOYBEAN).decrement(1);
                    useWaterBucket(be);
                    be.inventory.get(SLOT_SLIME).decrement(1);
                    ItemStack output = be.inventory.get(SLOT_OUTPUT);
                    if (output.isEmpty()) {
                        be.inventory.set(SLOT_OUTPUT, new ItemStack(ModMaterials.TOFU, 2));
                    } else {
                        output.increment(2);
                    }
                }
                dirty = true;
            }
        } else {
            if (be.progress > 0) { be.progress = 0; dirty = true; }
        }

        boolean isLit = be.fuelBurnTime > 0 && hasIngredients && canOutput;
        if (state.get(XiushuiRenBlock.LIT) != isLit) {
            world.setBlockState(pos, state.with(XiushuiRenBlock.LIT, isLit), 3);
        }
        if (dirty) markDirty(world, pos, state);
    }

    private static void useWaterBucket(XiushuiRenBlockEntity be) {
        ItemStack waterBucket = be.inventory.get(SLOT_WATER);
        int uses = waterBucket.getOrCreateNbt().getInt(WATER_BUCKET_USES_KEY) + 1;
        if (uses >= WATER_BUCKET_MAX_USES) {
            be.inventory.set(SLOT_WATER, new ItemStack(Items.BUCKET));
        } else {
            waterBucket.getOrCreateNbt().putInt(WATER_BUCKET_USES_KEY, uses);
        }
    }

    private static int getFuelBurnTime(ItemStack stack) {
        if (stack.isEmpty()) return 0;
        String id = Registries.ITEM.getId(stack.getItem()).toString();
        return switch (id) {
            case "minecraft:coal", "minecraft:charcoal" -> 1600;
            case "minecraft:stick" -> 100;
            case "minecraft:oak_planks", "minecraft:spruce_planks",
                 "minecraft:birch_planks", "minecraft:jungle_planks",
                 "minecraft:acacia_planks", "minecraft:dark_oak_planks" -> 300;
            case "minecraft:oak_log", "minecraft:spruce_log",
                 "minecraft:birch_log", "minecraft:jungle_log",
                 "minecraft:acacia_log", "minecraft:dark_oak_log" -> 300;
            case "minecraft:lava_bucket" -> 20000;
            default -> 0;
        };
    }
}
