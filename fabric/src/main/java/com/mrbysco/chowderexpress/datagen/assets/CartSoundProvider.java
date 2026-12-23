package com.mrbysco.chowderexpress.datagen.assets;

import com.mrbysco.chowderexpress.Constants;
import com.mrbysco.chowderexpress.registration.CartRegistry;
import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

import java.util.concurrent.CompletableFuture;

public class CartSoundProvider extends FabricSoundsProvider {
	public CartSoundProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected void configure(HolderLookup.Provider registryLookup, SoundExporter exporter) {
		exporter.add(
				CartRegistry.MM_SOUP.get(), SoundTypeBuilder.of()
						.subtitle(modSubtitle(CartRegistry.MM_SOUP.getId()))
						.sound(
								sound(Constants.modLoc("mm_soup"))
						)
		);

		exporter.add(
				CartRegistry.EMPTY_BOWL.get(), SoundTypeBuilder.of()
						.subtitle(modSubtitle(CartRegistry.EMPTY_BOWL.getId()))
						.sound(sound(Identifier.withDefaultNamespace("item/bucket/empty1")))
						.sound(sound(Identifier.withDefaultNamespace("item/bucket/empty1")).pitch(0.9F))
						.sound(sound(Identifier.withDefaultNamespace("item/bucket/empty2")))
						.sound(sound(Identifier.withDefaultNamespace("item/bucket/empty3")))
		);

		exporter.add(
				CartRegistry.FILL_BOWL.get(), SoundTypeBuilder.of()
						.subtitle(modSubtitle(CartRegistry.FILL_BOWL.getId()))
						.sound(sound(Identifier.withDefaultNamespace("item/bucket/fill1")))
						.sound(sound(Identifier.withDefaultNamespace("item/bucket/fill2")))
						.sound(sound(Identifier.withDefaultNamespace("item/bucket/fill3")))
		);
	}

	private SoundTypeBuilder.RegistrationBuilder sound(Identifier name) {
		return SoundTypeBuilder.RegistrationBuilder.create(SoundTypeBuilder.RegistrationType.FILE, name);
	}

	public String modSubtitle(Identifier id) {
		return Constants.MOD_ID + ".subtitle." + id.getPath();
	}

	@Override
	public String getName() {
		return "Chowder Express Sounds";
	}
}