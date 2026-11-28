package maulve.scythes.block;

import maulve.scythes.MaulvesScythes;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {
	public static final TagKey<Block> SCYTHES_CUTTABLE = createTag("scythes_cuttable");
	public static final TagKey<Block> SCYTHES_SWEEP_CUTTABLE = createTag("scythes_sweep_cuttable");

	private static TagKey<Block> createTag(String name) {
		return TagKey.create(Registries.BLOCK, MaulvesScythes.id(name));
	}
}
