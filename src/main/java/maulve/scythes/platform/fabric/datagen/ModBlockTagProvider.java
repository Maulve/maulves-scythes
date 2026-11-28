package maulve.scythes.platform.fabric.datagen;

//? fabric {

import maulve.scythes.block.ModBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
	public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {
		valueLookupBuilder(ModBlockTags.SCYTHES_CUTTABLE)
				.add(Blocks.COBWEB, Blocks.SUGAR_CANE)
				.forceAddTag(BlockTags.LEAVES)
				.forceAddTag(BlockTags.FLOWERS)
				.forceAddTag(BlockTags.SAPLINGS)
				.forceAddTag(BlockTags.CROPS)
				.forceAddTag(BlockTags.REPLACEABLE_BY_TREES)
				.forceAddTag(BlockTags.SWORD_EFFICIENT);

		valueLookupBuilder(ModBlockTags.SCYTHES_SWEEP_CUTTABLE)
				.add(Blocks.SUGAR_CANE)
				.forceAddTag(BlockTags.CROPS)
				.forceAddTag(BlockTags.FLOWERS)
				.forceAddTag(BlockTags.REPLACEABLE_BY_TREES)
				.forceAddTag(BlockTags.SWORD_EFFICIENT);
	}
}
//? }
