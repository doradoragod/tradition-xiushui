package zinc.tdxs.block.BBlock;

import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.BlockView;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.jetbrains.annotations.Nullable;
import zinc.tdxs.block.entity.StoneMillBlockEntity;
import zinc.tdxs.item.ModCrops;
import zinc.tdxs.item.ModMaterials;

public class StoneMillBlock extends BlockWithEntity {
    public static final IntProperty GRIND = IntProperty.of("grind", 0, 4);
    public static final IntProperty ROTATION = IntProperty.of("rotation", 0, 15);
    private static final VoxelShape STATIC_SHAPE = VoxelShapes.union(
            Block.createCuboidShape(2, 0, 14, 3, 4, 15),
            Block.createCuboidShape(2, 2, 2, 3, 3, 14),
            Block.createCuboidShape(3, 2, 7, 15, 3, 9),
            Block.createCuboidShape(2, 4, 4, 3, 5, 12),
            Block.createCuboidShape(2, 3, 3, 12, 4, 13),
            Block.createCuboidShape(2, 4, 12, 12, 5, 13),
            Block.createCuboidShape(2, 4, 3, 12, 5, 4),
            Block.createCuboidShape(11, 4, 4, 12, 5, 7),
            Block.createCuboidShape(12, 3, 6, 13, 4, 9),
            Block.createCuboidShape(11, 4, 9, 12, 5, 12),
            Block.createCuboidShape(12, 4, 9, 14, 5, 10),
            Block.createCuboidShape(13, 4, 7, 14, 5, 9),
            Block.createCuboidShape(13, 3, 7, 14, 4, 10),
            Block.createCuboidShape(12, 3, 9, 13, 4, 10),
            Block.createCuboidShape(2, 0, 1, 3, 4, 2),
            Block.createCuboidShape(15, 0, 7, 16, 4, 9)
    );
    private static final double[][] ROTATING_ELEMENTS = {
            {4, 4, 5, 10, 9, 11},
            {6, 6, 13, 7, 9, 14},
            {6, 6, 11, 7, 7, 13}
    };
    private static final VoxelShape[] ROTATED_SHAPES = createRotatedShapes();

    public StoneMillBlock(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState().with(GRIND, 0).with(ROTATION, 0));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(GRIND, ROTATION);
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return ROTATED_SHAPES[state.get(ROTATION)];
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return ROTATED_SHAPES[state.get(ROTATION)];
    }

    private static VoxelShape[] createRotatedShapes() {
        VoxelShape[] shapes = new VoxelShape[16];
        for (int step = 0; step < shapes.length; step++) {
            double angle = Math.toRadians(step * 22.5);
            VoxelShape movingShape = VoxelShapes.empty();
            for (double[] element : ROTATING_ELEMENTS) {
                movingShape = VoxelShapes.union(movingShape, rasterizeRotatedElement(element, angle));
            }
            shapes[step] = VoxelShapes.union(STATIC_SHAPE, movingShape);
        }
        return shapes;
    }

    private static VoxelShape rasterizeRotatedElement(double[] element, double angle) {
        double centerX = 7.0;
        double centerZ = 8.0;
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        double minX = Double.POSITIVE_INFINITY;
        double maxX = Double.NEGATIVE_INFINITY;
        double minZ = Double.POSITIVE_INFINITY;
        double maxZ = Double.NEGATIVE_INFINITY;

        for (double sourceX : new double[]{element[0], element[3]}) {
            for (double sourceZ : new double[]{element[2], element[5]}) {
                double dx = sourceX - centerX;
                double dz = sourceZ - centerZ;
                double rotatedX = centerX + cos * dx - sin * dz;
                double rotatedZ = centerZ + sin * dx + cos * dz;
                minX = Math.min(minX, rotatedX);
                maxX = Math.max(maxX, rotatedX);
                minZ = Math.min(minZ, rotatedZ);
                maxZ = Math.max(maxZ, rotatedZ);
            }
        }

        VoxelShape shape = VoxelShapes.empty();
        for (int x = (int) Math.floor(minX); x < (int) Math.ceil(maxX); x++) {
            for (int z = (int) Math.floor(minZ); z < (int) Math.ceil(maxZ); z++) {
                double dx = x + 0.5 - centerX;
                double dz = z + 0.5 - centerZ;
                double sourceX = centerX + cos * dx + sin * dz;
                double sourceZ = centerZ - sin * dx + cos * dz;
                if (sourceX >= element[0] && sourceX < element[3]
                        && sourceZ >= element[2] && sourceZ < element[5]) {
                    shape = VoxelShapes.union(shape,
                            Block.createCuboidShape(x, element[1], z, x + 1, element[4], z + 1));
                }
            }
        }
        return shape;
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new StoneMillBlockEntity(pos, state);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        ItemStack heldStack = player.getStackInHand(hand);
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (!(blockEntity instanceof StoneMillBlockEntity mill)) {
            return ActionResult.PASS;
        }

        int targetRotation = state.get(GRIND) * 4 % 16;
        if (state.get(ROTATION) != targetRotation) {
            return ActionResult.success(world.isClient);
        }

        if (player.isSneaking() && heldStack.isEmpty() && !mill.getOutput().isEmpty()) {
            if (!world.isClient) {
                ItemStack output = mill.takeOutput();
                if (!player.getInventory().insertStack(output)) {
                    player.dropItem(output, false);
                }
            }
            return ActionResult.success(world.isClient);
        }

        if (mill.getInput().isEmpty()) {
            if (getOutputItem(heldStack) == null) {
                return ActionResult.PASS;
            }
            if (!world.isClient) {
                mill.setInput(heldStack.copyWithCount(1));
                if (!player.getAbilities().creativeMode) {
                    heldStack.decrement(1);
                }
                world.setBlockState(pos, state.with(GRIND, 0).with(ROTATION, 0), Block.NOTIFY_ALL);
                world.playSound(null, pos, SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.BLOCKS, 0.5F, 0.8F);
            }
            return ActionResult.success(world.isClient);
        }

        if (!heldStack.isEmpty()) {
            return ActionResult.PASS;
        }

        if (!world.isClient) {
            int nextGrind = state.get(GRIND) + 1;
            world.playSound(null, pos, SoundEvents.BLOCK_GRINDSTONE_USE, SoundCategory.BLOCKS, 0.8F, 0.9F + nextGrind * 0.04F);

            if (nextGrind >= 4) {
                Item outputItem = getOutputItem(mill.getInput());
                ItemStack outputStack = outputItem == null ? ItemStack.EMPTY : new ItemStack(outputItem);
                if (!mill.canAcceptOutput(outputStack)) {
                    return ActionResult.SUCCESS;
                }
                mill.consumeOneInput();
                mill.addOutput(outputStack);
                world.setBlockState(pos, state.with(GRIND, 0), Block.NOTIFY_ALL);
                world.scheduleBlockTick(pos, this, 1);
            } else {
                world.setBlockState(pos, state.with(GRIND, nextGrind), Block.NOTIFY_ALL);
                world.scheduleBlockTick(pos, this, 1);
            }
        }

        return ActionResult.success(world.isClient);
    }

    @Override
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int currentRotation = state.get(ROTATION);
        int targetRotation = state.get(GRIND) * 4 % 16;
        if (currentRotation == targetRotation) {
            return;
        }

        int nextRotation = (currentRotation + 1) % 16;
        world.setBlockState(pos, state.with(ROTATION, nextRotation), Block.NOTIFY_ALL);
        if (nextRotation != targetRotation) {
            world.scheduleBlockTick(pos, this, 1);
        }
    }

    @Override
    public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
        if (state.getBlock() != newState.getBlock()) {
            BlockEntity blockEntity = world.getBlockEntity(pos);
            if (blockEntity instanceof StoneMillBlockEntity mill) {
                net.minecraft.util.ItemScatterer.spawn(world, pos, mill);
            }
        }
        super.onStateReplaced(state, world, pos, newState, moved);
    }

    private static Item getOutputItem(ItemStack heldStack) {
        if (heldStack.isOf(ModCrops.Sweet_Potato)) {
            return ModMaterials.Sweet_Potato_Flour;
        }
        if (heldStack.isOf(Items.WHEAT)) {
            return ModMaterials.Wheat_Flour;
        }
        if (heldStack.isOf(ModMaterials.PEANUT)) {
            return ModMaterials.CRUSHED_PEANUT;
        }
        return null;
    }
}

