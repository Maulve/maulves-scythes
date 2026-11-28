package maulve.scythes.item;

import maulve.scythes.block.ModBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

// >= 1.21.11 changes how weapons are defined, so they now extend Item and are defined in datagen

public class ScytheItem extends
		//? < 1.21.11
		//SwordItem
	    //? >= 1.21.11
	    Item
{
	//? if <= 1.20.4 {
	/*public ScytheItem(Tier tier, float attackDamage, float attackSpeed, Properties properties) {
		super(tier, (int) attackDamage, attackSpeed, properties);
	}
	*///? } else if < 1.21.4 {
	/*public ScytheItem(Tier tier, float attackDamage, float attackSpeed, Properties properties) {
		super(tier, properties.attributes(SwordItem.createAttributes(tier, (int) attackDamage, attackSpeed)));
	}
	*///? } else if < 1.21.11 {
	/*public ScytheItem(ToolMaterial toolMaterial, float attackDamage, float attackSpeed, Properties properties) {
		super(toolMaterial, attackDamage, attackSpeed, properties);
	}
	*///? } else {
	public ScytheItem(Properties properties) {
		super(properties);
	}
	//?}

	@Override
	//? if >= 1.21.11 {
	public boolean canDestroyBlock(@NonNull ItemStack stack, @NonNull BlockState state, @NonNull Level level, @NonNull BlockPos pos, @NonNull LivingEntity entity) {
	//? } else {
	/*public boolean canAttackBlock(BlockState state, Level level, BlockPos pos, Player player) {
		*///? }
		return allowedToMine(state);
	}

	@Override
	public float getDestroySpeed(@NonNull ItemStack stack, @NonNull BlockState state) {
		if (allowedToMine(state)) {
			return super.getDestroySpeed(stack, state);
		} else {
			return 0.0F;
		}
	}

	@Override
	public boolean mineBlock(@NonNull ItemStack stack, @NonNull Level level, @NonNull BlockState state, @NonNull BlockPos pos, @NonNull LivingEntity miningEntity) {
		Player player = null;

		if (miningEntity instanceof Player) {
			player = (Player) miningEntity;
		}

		assert player != null;
		mine2x3(level, pos, player);

		if (state.getDestroySpeed(level, pos) != 0.0F) {
			//? >= 1.21.1
			stack.hurtAndBreak(2, miningEntity, EquipmentSlot.MAINHAND);
			//? <= 1.20.4
			//stack.hurtAndBreak(2, miningEntity, (entity) -> entity.broadcastBreakEvent(EquipmentSlot.MAINHAND));
		}
		return true;
	}

	private void mine2x3(Level level, BlockPos originPos, Player miner) {
		BlockPos[] gridPositions;

		if (miner.getDirection() == Direction.SOUTH) {
			gridPositions = new BlockPos[]{
					new BlockPos(originPos.getX() + 1, originPos.getY(), originPos.getZ()),
					new BlockPos(originPos.getX() - 1, originPos.getY(), originPos.getZ()),
					new BlockPos(originPos.getX() + 1, originPos.getY(), originPos.getZ() + 1),
					new BlockPos(originPos.getX() - 1, originPos.getY(), originPos.getZ() + 1),
					new BlockPos(originPos.getX(), originPos.getY(), originPos.getZ() + 1),
			};
		} else if (miner.getDirection() == Direction.NORTH) {
			gridPositions = new BlockPos[]{
					new BlockPos(originPos.getX() + 1, originPos.getY(), originPos.getZ()),
					new BlockPos(originPos.getX() - 1, originPos.getY(), originPos.getZ()),
					new BlockPos(originPos.getX() + 1, originPos.getY(), originPos.getZ() - 1),
					new BlockPos(originPos.getX() - 1, originPos.getY(), originPos.getZ() - 1),
					new BlockPos(originPos.getX(), originPos.getY(), originPos.getZ() - 1),
			};
		} else if (miner.getDirection() == Direction.EAST) {
			gridPositions = new BlockPos[]{
					new BlockPos(originPos.getX(), originPos.getY(), originPos.getZ() + 1),
					new BlockPos(originPos.getX(), originPos.getY(), originPos.getZ() - 1),
					new BlockPos(originPos.getX() + 1, originPos.getY(), originPos.getZ() + 1),
					new BlockPos(originPos.getX() + 1, originPos.getY(), originPos.getZ() - 1),
					new BlockPos(originPos.getX() + 1, originPos.getY(), originPos.getZ()),
			};
		} else if (miner.getDirection() == Direction.WEST) {
			gridPositions = new BlockPos[]{
					new BlockPos(originPos.getX(), originPos.getY(), originPos.getZ() + 1),
					new BlockPos(originPos.getX(), originPos.getY(), originPos.getZ() - 1),
					new BlockPos(originPos.getX() - 1, originPos.getY(), originPos.getZ() + 1),
					new BlockPos(originPos.getX() - 1, originPos.getY(), originPos.getZ() - 1),
					new BlockPos(originPos.getX() - 1, originPos.getY(), originPos.getZ()),
			};
		} else {
			gridPositions = new BlockPos[]{};
		}

		for (BlockPos pos : gridPositions) {
			BlockState state = level.getBlockState(pos);
			if (allowedToSweepMine(state)) {
				level.destroyBlock(pos, !miner.isCreative(), miner);
			}
		}
	}


	private boolean allowedToMine(BlockState state) {
		return state.is(ModBlockTags.SCYTHES_CUTTABLE);
	}
	private boolean allowedToSweepMine(BlockState state) {
		return state.is(ModBlockTags.SCYTHES_SWEEP_CUTTABLE);
	}

}
