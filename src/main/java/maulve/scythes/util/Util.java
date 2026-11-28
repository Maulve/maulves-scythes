package maulve.scythes.util;

import net.minecraft.world.level.block.Block;

import java.util.List;

public class Util {

	public static boolean isAnyBlock(Object value, List<Class<? extends Block>> allowedBlockTypes) {
		return allowedBlockTypes.stream().anyMatch(clazz -> clazz.isInstance(value));
	}
}
