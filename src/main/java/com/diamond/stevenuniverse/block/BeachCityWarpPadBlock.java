package com.diamond.stevenuniverse.block;

import com.diamond.stevenuniverse.worldgen.dimension.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.common.util.ITeleporter;

import java.util.function.Function;

public class BeachCityWarpPadBlock extends Block {
    private static final VoxelShape SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 4.0, 16.0);

    public BeachCityWarpPadBlock(Properties properties) {
        super(properties);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        if (!level.isClientSide && entity instanceof ServerPlayer player) {
            if (player.getPortalCooldown() > 0) {
                return;
            }

            ServerLevel currentLevel = (ServerLevel) level;
            ServerLevel targetLevel = currentLevel.dimension().equals(ModDimensions.BEACH_CITY_LEVEL_KEY)
                    ? currentLevel.getServer().getLevel(Level.OVERWORLD)
                    : currentLevel.getServer().getLevel(ModDimensions.BEACH_CITY_LEVEL_KEY);

            if (targetLevel != null) {
                player.setPortalCooldown(100);
                BlockPos targetPos = new BlockPos(pos.getX(), pos.getY(), pos.getZ());

                // Ensure a safe 3x3 platform and matching Warp Pad exist at destination
                if (!targetLevel.getBlockState(targetPos).is(ModBlocks.BEACH_CITY_WARP_PAD.get())) {
                    for (int dx = -1; dx <= 1; dx++) {
                        for (int dz = -1; dz <= 1; dz++) {
                            BlockPos floorPos = targetPos.offset(dx, -1, dz);
                            if (targetLevel.isEmptyBlock(floorPos) || targetLevel.getBlockState(floorPos).getFluidState().isSource()) {
                                targetLevel.setBlockAndUpdate(floorPos, net.minecraft.world.level.block.Blocks.SMOOTH_STONE.defaultBlockState());
                            }
                        }
                    }
                    targetLevel.setBlockAndUpdate(targetPos, ModBlocks.BEACH_CITY_WARP_PAD.get().defaultBlockState());
                    targetLevel.setBlockAndUpdate(targetPos.above(), net.minecraft.world.level.block.Blocks.AIR.defaultBlockState());
                    targetLevel.setBlockAndUpdate(targetPos.above(2), net.minecraft.world.level.block.Blocks.AIR.defaultBlockState());
                }

                double x = targetPos.getX() + 0.5;
                double y = targetPos.getY() + 1.0;
                double z = targetPos.getZ() + 0.5;

                player.changeDimension(targetLevel, new ITeleporter() {
                    @Override
                    public Entity placeEntity(Entity e, ServerLevel currentWorld, ServerLevel destWorld,
                                              float yaw, Function<Boolean, Entity> repositionEntity) {
                        Entity placed = repositionEntity.apply(false);
                        placed.teleportTo(x, y, z);
                        return placed;
                    }
                });

                player.displayClientMessage(
                        Component.literal(targetLevel.dimension().equals(ModDimensions.BEACH_CITY_LEVEL_KEY)
                                ? "Warping to Beach City..."
                                : "Returning to the Overworld..."),
                        true);
            }
        }
        super.stepOn(level, pos, state, entity);
    }
}