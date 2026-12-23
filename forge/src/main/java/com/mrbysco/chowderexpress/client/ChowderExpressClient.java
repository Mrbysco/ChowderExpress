package com.mrbysco.chowderexpress.client;

import com.mrbysco.chowderexpress.Constants;
import com.mrbysco.chowderexpress.client.model.SoupModel;
import com.mrbysco.chowderexpress.client.pipeline.CartRenderPipelines;
import com.mrbysco.chowderexpress.client.renderer.SoupCartRenderer;
import com.mrbysco.chowderexpress.registration.CartRegistry;
import com.mrbysco.chowderexpress.registration.RegistryObject;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class ChowderExpressClient {
	public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERS = DependentDeferredRegister.createEntityRenderers(Constants.MOD_ID);

	public ChowderExpressClient(IEventBus eventBus) {
		ENTITY_RENDERS.register(eventBus);
		eventBus.addListener(this::registerPipelines);
		eventBus.addListener(this::registerLayerDefinitions);
	}

	public void registerPipelines(RegisterRenderPipelinesEvent event) {
		event.registerStaticPipeline(CartRenderPipelines.SOUP, RenderPassLayouts.COLOR_DEPTH);
	}

	public void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(SoupModellayer.SOUP, SoupModel::createBodyLayer);
	}

	public static DeferredHolder<?, ?> SOUP = registerRenderer(CartRegistry.SOUP_CART, SoupCartRenderer::new);

	public static <E extends Entity> DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<E>> registerRenderer(
			RegistryObject<? extends EntityType<? extends E>> registryObject, EntityRendererProvider<E> provider) {
		return ENTITY_RENDERS.register(registryObject.getId().getPath(), () -> provider);
	}
}
