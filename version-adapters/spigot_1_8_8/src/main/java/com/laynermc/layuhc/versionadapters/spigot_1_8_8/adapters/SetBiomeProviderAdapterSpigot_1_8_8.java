package com.laynermc.layuhc.versionadapters.spigot_1_8_8.adapters;

import org.bukkit.WorldCreator;

import com.laynermc.layuhc.versionadapters.adapters.SetBiomeProviderAdapter;
import com.google.auto.service.AutoService;

import io.papermc.lib.PaperLib;

@AutoService(SetBiomeProviderAdapter.class)
public class SetBiomeProviderAdapterSpigot_1_8_8 implements SetBiomeProviderAdapter {

	@Override
	public boolean isCompatible() {
		return PaperLib.isVersion(8, 8) && !PaperLib.isVersion(17, 1);
	}

	@Override
	public void setBiomeProvider(WorldCreator worldCreator, String biomeProvider) {
		// Does nothing, BiomeProvider doesn't exist on these versions
	}

}
