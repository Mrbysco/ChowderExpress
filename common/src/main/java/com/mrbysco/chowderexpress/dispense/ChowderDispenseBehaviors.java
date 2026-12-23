package com.mrbysco.chowderexpress.dispense;

import com.mrbysco.chowderexpress.Constants;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;

import java.util.List;

public class ChowderDispenseBehaviors {
	private static final ResourceKey<List<DispenseBehavior>> SOUPCART = key("soupcart");

	public static void bootstrap(BootstrapContext<List<DispenseBehavior>> context) {
		context.register(SOUPCART, List.of(PlaceSoupCartDispenseBehavior.INSTANCE, DropItemDispenseBehavior.INSTANCE));
	}

	private static ResourceKey<List<DispenseBehavior>> key(String id) {
		return ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Constants.modLoc(id));
	}
}