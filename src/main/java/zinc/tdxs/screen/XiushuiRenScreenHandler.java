package zinc.tdxs.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ArrayPropertyDelegate;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import zinc.tdxs.TraditionXiushui;
import zinc.tdxs.block.entity.XiushuiRenBlockEntity;
import zinc.tdxs.item.ModMaterials;

public class XiushuiRenScreenHandler extends ScreenHandler {
    private final Inventory inventory;
    private final PropertyDelegate propertyDelegate;

    public XiushuiRenScreenHandler(int syncId, PlayerInventory playerInventory) {
        this(syncId, playerInventory, new SimpleInventory(5), new ArrayPropertyDelegate(3));
    }

    public XiushuiRenScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate propertyDelegate) {
        super(TraditionXiushui.XIUSHUIREN_SCREEN_HANDLER, syncId);
        this.inventory = inventory;
        this.propertyDelegate = propertyDelegate;
        checkSize(inventory, 5);
        inventory.onOpen(playerInventory.player);
        addProperties(propertyDelegate);

        // Input slot 0: Soybean
        this.addSlot(new Slot(inventory, 0, 26, 17) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return stack.isOf(ModMaterials.SOYBEAN);
            }
        });
        // Input slot 1: Water bucket
        this.addSlot(new Slot(inventory, 1, 52, 17) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return stack.isOf(Items.WATER_BUCKET);
            }
        });
        // Input slot 2: Slime ball
        this.addSlot(new Slot(inventory, 2, 78, 17) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return stack.isOf(Items.SLIME_BALL);
            }
        });
        // Fuel slot
        this.addSlot(new Slot(inventory, 3, 52, 53));
        // Output slot
        this.addSlot(new Slot(inventory, 4, 134, 17) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return false;
            }
        });

        // Player inventory
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        // Hotbar
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }
    }

    public int getProgress() {
        return propertyDelegate.get(0);
    }

    public int getFuelBurnTime() {
        return propertyDelegate.get(1);
    }

    public int getFuelTotalTime() {
        return propertyDelegate.get(2);
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int slotIndex) {
        ItemStack newStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(slotIndex);
        if (slot.hasStack()) {
            ItemStack originalStack = slot.getStack();
            newStack = originalStack.copy();
            if (slotIndex < 5) {
                if (!this.insertItem(originalStack, 5, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.insertItem(originalStack, 0, 4, false)) {
                return ItemStack.EMPTY;
            }
            if (originalStack.isEmpty()) {
                slot.setStack(ItemStack.EMPTY);
            } else {
                slot.markDirty();
            }
        }
        return newStack;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return this.inventory.canPlayerUse(player);
    }
}
