package tess.vs.valkyriensable.content.block;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.MapCodec;
import dev.ryanhcode.sable.ActiveSableCompanion;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.mixinterface.plot.SubLevelContainerHolder;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import tess.vs.valkyriensable.content.util.Assembly;

import java.util.EnumMap;

public class VeryOriginalSticker extends FaceAttachedHorizontalDirectionalBlock {
    private static MapCodec<VeryOriginalSticker> codec = simpleCodec(VeryOriginalSticker::new);

    protected VeryOriginalSticker(Properties properties) {
        super(properties);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder.add(FACE, FACING));
    }

    @Override
    protected MapCodec<? extends FaceAttachedHorizontalDirectionalBlock> codec() {
        return codec;
    }


    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return voxelShapes.get(getConnectedDirection(blockState));
    }

    private static EnumMap<Direction, VoxelShape> voxelShapes = new EnumMap<>(ImmutableMap.of(
            Direction.NORTH, Block.box(2.0, 2.0, 15.0, 14.0, 14.0, 16.0),
            Direction.SOUTH, Block.box(2.0, 2.0, 0.0, 14.0, 14.0, 1.0),
            Direction.EAST, Block.box(0.0, 2.0, 2.0, 1.0, 14.0, 14.0),
            Direction.WEST, Block.box(15.0, 2.0, 2.0, 16.0, 14.0, 14.0),
            Direction.UP, Block.box(2.0, 0.0, 2.0, 14.0, 1.0, 14.0),
            Direction.DOWN, Block.box(2.0, 15.0, 2.0, 14.0, 16.0, 14.0)
    ));

    public static class VeryOriginalStickerVS extends VeryOriginalSticker {
        public VeryOriginalStickerVS(Properties properties) {
            super(properties);
        }

        @Override
        protected void onPlace(BlockState blockState, Level level, BlockPos blockPos, BlockState blockState1, boolean b) {
            super.onPlace(blockState, level, blockPos, blockState1, b);
            if (!(level instanceof SubLevelContainerHolder cGetter) || !(cGetter.sable$getPlotContainer() instanceof ServerSubLevelContainer)) {
                return;
            }
            ServerSubLevel sb = (ServerSubLevel) ActiveSableCompanion.INSTANCE.getContaining(level, blockPos);
            if (sb != null) {
                Assembly.toVS(sb);
            }
        }
    }

    public static class VeryOriginalStickerSable extends VeryOriginalSticker {
        public VeryOriginalStickerSable(Properties properties) {
            super(properties);
        }

        @Override
        protected void onPlace(BlockState blockState, Level level, BlockPos blockPos, BlockState blockState1, boolean b) {
            super.onPlace(blockState, level, blockPos, blockState1, b);
            if (!(level instanceof ServerLevel))
                return;
            ServerShip ship = (ServerShip) ValkyrienSkies.getShipManagingBlock(level, blockPos);
            if (ship != null) {
                Assembly.toSable(ship);
            }
        }
    }
}
