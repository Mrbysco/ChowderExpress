package com.mrbysco.chowderexpress;

import com.mrbysco.chowderexpress.client.SoupModellayer;
import com.mrbysco.chowderexpress.client.model.SoupModel;
import com.mrbysco.chowderexpress.client.renderer.SoupCartRenderer;
import com.mrbysco.chowderexpress.registration.CartRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.WritableRegistry;

public class ChowderExpressClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		WritableRegistry<EntityRendererProvider<?>> registry =
				(WritableRegistry<EntityRendererProvider<?>>) BuiltInClientRegistries.ENTITY_RENDERER;

		ModelLayerRegistry.registerModelLayer(SoupModellayer.SOUP, SoupModel::createBodyLayer);
		EntityRenderers.register(registry, CartRegistry.SOUP_CART.get(), SoupCartRenderer::new);
	}
}
