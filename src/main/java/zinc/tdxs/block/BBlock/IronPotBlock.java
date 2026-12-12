package zinc.tdxs.block.BBlock;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import zinc.tdxs.item.ModMaterials;

public class IronPotBlock extends Block {
    public static final IntProperty LIQUID = IntProperty.of("liquid", 0, 2);
    public static final IntProperty PROGRESS = IntProperty.of("progress", 0, 4);

    public IronPotBlock(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState().with(LIQUID, 0).with(PROGRESS, 0));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(LIQUID, PROGRESS);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        ItemStack heldStack = player.getStackInHand(hand);
        int liquid = state.get(LIQUID);
        int progress = state.get(PROGRESS);

        // Empty pot + water bucket → fill with water
        if (liquid == 0 && heldStack.isOf(Items.WATER_BUCKET)) {
            if (!world.isClient) {
                world.setBlockState(pos, state.with(LIQUID, 1).with(PROGRESS, 0), Block.NOTIFY_ALL);
                player.setStackInHand(hand, new ItemStack(Items.BUCKET));
                world.playSound(null, pos, SoundEvents.ITEM_BUCKET_EMPTY, SoundCategory.BLOCKS, 1.0F, 1.0F);
            }
            return ActionResult.success(world.isClient);
        }

        // Empty pot + peanut oil → fill with oil
        if (liquid == 0 && heldStack.isOf(ModMaterials.PEANUT_OIL)) {
            if (!world.isClient) {
                world.setBlockState(pos, state.with(LIQUID, 2).with(PROGRESS, 0), Block.NOTIFY_ALL);
                if (!player.isCreative()) {
                    heldStack.decrement(1);
                }
                world.playSound(null, pos, SoundEvents.ITEM_BUCKET_EMPTY, SoundCategory.BLOCKS, 1.0F, 1.0F);
            }
            return ActionResult.success(world.isClient);
        }

        // Water pot + soybean → start cooking
        if (liquid == 1 && progress == 0 && heldStack.isOf(ModMaterials.SOYBEAN)) {
            if (!world.isClient) {
                heldStack.decrement(1);
                world.setBlockState(pos, state.with(PROGRESS, 1), Block.NOTIFY_ALL);
                world.playSound(null, pos, SoundEvents.BLOCK_BUBBLE_COLUMN_BUBBLE_POP, SoundCategory.BLOCKS, 0.8F, 1.0F);
            }
            return ActionResult.success(world.isClient);
        }

        // Oil pot + peanut → start cooking
        if (liquid == 2 && progress == 0 && heldStack.isOf(ModMaterials.PEANUT)) {
            if (!world.isClient) {
                heldStack.decrement(1);
                world.setBlockState(pos, state.with(PROGRESS, 1), Block.NOTIFY_ALL);
                world.playSound(null, pos, SoundEvents.BLOCK_BUBBLE_COLUMN_BUBBLE_POP, SoundCategory.BLOCKS, 0.8F, 1.0F);
            }
            return ActionResult.success(world.isClient);
        }

        // Cooking in progress (progress 1-3) → advance
        if (progress >= 1 && progress <= 3) {
            if (!world.isClient) {
                world.setBlockState(pos, state.with(PROGRESS, progress + 1), Block.NOTIFY_ALL);
                world.playSound(null, pos, SoundEvents.BLOCK_BUBBLE_COLUMN_BUBBLE_POP, SoundCategory.BLOCKS, 0.8F, 1.0F);
            }
            return ActionResult.success(world.isClient);
        }

        // Cooking done (progress 4) → take result
        if (progress == 4) {
            if (!world.isClient) {
                ItemStack result;
                if (liquid == 1) {
                    result = new ItemStack(ModMaterials.TOFU, 2);
                } else {
                    result = new ItemStack(ModMaterials.PEANUT_OIL, 1);
                }
                if (!player.getInventory().insertStack(result)) {
                    player.dropItem(result, false);
                }
                world.setBlockState(pos, state.with(LIQUID, 0).with(PROGRESS, 0), Block.NOTIFY_ALL);
                world.playSound(null, pos, SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.BLOCKS, 1.0F, 1.0F);
            }
            return ActionResult.success(world.isClient);
        }

        return ActionResult.PASS;
    }
}
