package dev.ftb.mods.ftbultimine.shape;

import dev.ftb.mods.ftbultimine.config.FTBUltimineServerConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public record ShapeContext(ServerPlayer player, BlockPos pos, Direction face, BlockState original, BlockMatcher matcher, int maxBlocks) {
	public boolean check(BlockState state) {
		return matcher.actualCheck(original, state);
	}

	public BlockState block(BlockPos pos) {
		return player.level().getBlockState(pos);
	}

	public boolean check(BlockPos pos) {
		if (FTBUltimineServerConfig.IGNORE_OUTSIDE_WORLD_BORDER.get() && !player.level().getWorldBorder().isWithinBounds(pos)) {
			return false;
		}
		return check(block(pos));
	}
}