package maulve.scythes.enchantment;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;
//? neoforge && <= 1.20.4
//import net.neoforged.neoforge.registries.DeferredHolder;

public class ModEnchantmentRef {
	private final ResourceKey<Enchantment> key;

	//? neoforge && <= 1.20.4 {
	/*private DeferredHolder<Enchantment, ScytheEnchantment> holder;

	public ModEnchantmentRef(ResourceKey<Enchantment> key, DeferredHolder<Enchantment, ScytheEnchantment> holder) {
		this.key = key;
		this.holder = holder;
	}

	public Enchantment get() {
		return holder.get();
	}
	*///? } fabric && <= 1.20.4 {
	/*private final Enchantment instance;

	public ModEnchantmentRef(ResourceKey<Enchantment> key, Enchantment instance) {
		this.key = key;
		this.instance = instance;
	}

	public Enchantment get() {
		return instance;
	}

	*///? } >= 1.21.1 {
	public ModEnchantmentRef(ResourceKey<Enchantment> key) {
		this.key = key;
	}

	public Holder.Reference<Enchantment> get(RegistryAccess registryAccess) {
		//? if >= 1.21.4 {
		Registry<Enchantment> registry = registryAccess.lookupOrThrow(Registries.ENCHANTMENT);
		return registry.getOrThrow(key);
		//? } else {
		/*return registryAccess.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(key);
		 *///? }
	}
	//? }
}
