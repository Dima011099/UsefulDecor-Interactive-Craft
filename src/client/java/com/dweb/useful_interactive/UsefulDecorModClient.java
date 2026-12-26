package com.dweb.useful_interactive;

import com.dweb.useful_interactive.registry.blockentites.ModBlockEntites;
import com.dweb.useful_interactive.renders.BarometerRenderer;
import com.dweb.useful_interactive.ui.KeyCabinetScreen;
import com.dweb.useful_interactive.ui.ModScreenHandlers;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.WritableRegistry;

@SuppressWarnings("null")
public class UsefulDecorModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>)BuiltInClientRegistries.MENU_SCREEN,ModScreenHandlers.KEY_CABINET, KeyCabinetScreen::new);
        BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?, ?>>)BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,ModBlockEntites.WALL_CLOCK, WallClockRenderer::new);

		BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?, ?>>)BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntites.BAROMETER_ENTITY_TYPE, BarometerRenderer::new);
	}
}