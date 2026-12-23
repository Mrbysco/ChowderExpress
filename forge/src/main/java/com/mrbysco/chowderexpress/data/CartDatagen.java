package com.mrbysco.chowderexpress.data;

import com.mrbysco.chowderexpress.data.client.CartLanguageProvider;
import com.mrbysco.chowderexpress.data.client.CartModelProvider;
import com.mrbysco.chowderexpress.data.client.CartSoundProvider;
import com.mrbysco.chowderexpress.data.server.CartItemTagProvider;
import com.mrbysco.chowderexpress.data.server.CartRecipeProvider;
import com.mrbysco.chowderexpress.dispense.ChowderDispenseBehaviors;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber
public class CartDatagen {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.recipe(CartRecipeProvider::new);
		event.add(Registries.DISPENSE_BEHAVIOR, ChowderDispenseBehaviors::bootstrap);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.addProvider(CartItemTagProvider::new);

		event.addProvider(CartLanguageProvider::new);
		event.addProvider(CartModelProvider::new);
		event.addProvider(CartSoundProvider::new);
	}
}
