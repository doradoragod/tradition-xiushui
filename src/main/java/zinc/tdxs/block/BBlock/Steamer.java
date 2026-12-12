package zinc.tdxs.block.BBlock;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import zinc.tdxs.TraditionXiushui;
import zinc.tdxs.item.ModFoodComponents;

public class Steamer {
    public static final IntProperty BITES = IntProperty.of("bites", 0, 8);

    private static final VoxelShape FULL_STEAMER_SHAPE = VoxelShapes.union(
            Block.createCuboidShape(1.0, 0.0, 1.0, 15.0, 4.0, 15.0),
            Block.createCuboidShape(2.0, 1.0, 2.0, 14.0, 2.0, 14.0),
            Block.createCuboidShape(3.0, 2.0, 3.0, 13.0, 5.0, 13.0)
    );
    private static final VoxelShape EMPTY_STEAMER_SHAPE = VoxelShapes.union(
            Block.createCuboidShape(1.0, 0.0, 1.0, 15.0, 4.0, 15.0),
            Block.createCuboidShape(2.0, 1.0, 2.0, 14.0, 2.0, 14.0)
    );

    public static final Block STEAMER_BLOCK = registerBlock("steamer", new SteamerBlock(AbstractBlock.Settings.copy(Blocks.CAKE).nonOpaque()));
    public static final Item STEAMER_ITEM = registerItem("steamer_item", new BlockItem(STEAMER_BLOCK, new Item.Settings()));
    public static final Item EMPTY_STEAMER_ITEM = registerItem("empty_steamer", new Item(new Item.Settings()));

    private static Block registerBlock(String id, Block block) {
        return Registry.register(Registries.BLOCK, new Identifier(TraditionXiushui.MOD_ID, id), block);
    }

    private static Item registerItem(String id, Item item) {
        return Registry.register(Registries.ITEM, RegistryKey.of(Registries.ITEM.getKey(), new Identifier(TraditionXiushui.MOD_ID, id)), item);
    }

    public static void registerModBlocks() {
    }

    private static class SteamerBlock extends Block {
        private SteamerBlock(Settings settings) {
            super(settings);
            setDefaultState(getStateManager().getDefaultState().with(BITES, 0));
        }

        @Override
        protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
            builder.add(BITES);
        }

        @Override
        public BlockState getPlacementState(ItemPlacementContext ctx) {
            return getDefaultState().with(BITES, 0);
        }

        @Override
        public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
            int bites = state.get(BITES);

            if (bites < 8) {
                if (!player.canConsume(false)) {
                    return ActionResult.PASS;
                }

                if (!world.isClient) {
                    eatServing(player, world);

                    world.setBlockState(pos, state.with(BITES, bites + 1), Block.NOTIFY_ALL);

                    world.playSound(null, pos, SoundEvents.ENTITY_GENERIC_EAT, SoundCategory.BLOCKS, 0.8F, 1.0F);
                }

                return ActionResult.success(world.isClient);
            }

            if (!world.isClient) {
                ItemStack steamerStack = new ItemStack(EMPTY_STEAMER_ITEM);
                if (!player.getInventory().insertStack(steamerStack)) {
                    player.dropItem(steamerStack, false);
                }

                world.removeBlock(pos, false);
                world.playSound(null, pos, SoundEvents.BLOCK_BAMBOO_WOOD_PLACE, SoundCategory.BLOCKS, 0.8F, 1.0F);
            }

            return ActionResult.success(world.isClient);
        }

        private static void eatServing(PlayerEntity player, World world) {
            FoodComponent food = ModFoodComponents.SHAOZI;
            player.getHungerManager().add(food.getHunger(), food.getSaturationModifier());

            for (var pair : food.getStatusEffects()) {
                StatusEffectInstance effect = pair.getFirst();
                float chance = pair.getSecond();
                if (chance >= 1.0F || world.random.nextFloat() < chance) {
                    player.addStatusEffect(new StatusEffectInstance(effect));
                }
            }
        }

        @Override
        public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, net.minecraft.block.ShapeContext context) {
            return state.get(BITES) == 8 ? EMPTY_STEAMER_SHAPE : FULL_STEAMER_SHAPE;
        }

        @Override
        public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, net.minecraft.block.ShapeContext context) {
            return state.get(BITES) == 8 ? EMPTY_STEAMER_SHAPE : FULL_STEAMER_SHAPE;
        }

        @Override
        public VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
            return state.get(BITES) == 8 ? EMPTY_STEAMER_SHAPE : FULL_STEAMER_SHAPE;
        }

        @Override
        public VoxelShape getCullingShape(BlockState state, BlockView world, BlockPos pos) {
            return state.get(BITES) == 8 ? EMPTY_STEAMER_SHAPE : FULL_STEAMER_SHAPE;
        }
    }
}
