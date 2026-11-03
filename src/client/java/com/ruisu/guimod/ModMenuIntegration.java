package com.ruisu.guimod;

import com.ruisu.guimod.settings.HudSettingsScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

/**
 * Adds a config button in Mod Menu that opens the settings page. Only loaded when Mod Menu is installed.
 */
public class ModMenuIntegration implements ModMenuApi {
	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return HudSettingsScreen::new;
	}
}
