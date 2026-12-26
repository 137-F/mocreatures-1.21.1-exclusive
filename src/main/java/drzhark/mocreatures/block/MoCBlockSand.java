/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.block;

import com.mojang.serialization.MapCodec;
import drzhark.mocreatures.init.MoCBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.util.TriState;

public class MoCBlockSand extends FallingBlock {

    public static final MapCodec<MoCBlockSand> CODEC = simpleCodec(MoCBlockSand::new);

    public MoCBlockSand(BlockBehaviour.Properties properties) {
        super(properties
                .strength(0.5F)
                .sound(SoundType.SAND));
    }

    @Override
    protected MapCodec<? extends FallingBlock> codec() {
        return CODEC;
    }

    @Override
    public int getDustColor(BlockState state, BlockGetter world, BlockPos pos) {
        return 12107978;
    }

    @Override
    public TriState canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, Direction direction, BlockState plant) {
        if ((plant.is(Blocks.CACTUS) || plant.is(Blocks.DEAD_BUSH)) && this == MoCBlocks.silverSand.get()) {
            return TriState.TRUE;
        }
        return super.canSustainPlant(state, world, pos, direction, plant);
    }
}
