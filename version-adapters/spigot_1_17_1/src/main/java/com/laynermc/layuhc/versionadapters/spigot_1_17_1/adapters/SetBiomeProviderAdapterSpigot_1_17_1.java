package com.laynermc.layuhc.versionadapters.spigot_1_17_1.adapters;

import org.bukkit.WorldCreator;

import com.laynermc.layuhc.versionadapters.adapters.SetBiomeProviderAdapter;
import com.google.auto.service.AutoService;

import io.papermc.lib.PaperLib;

@AutoService(SetBiomeProviderAdapter.class)
public class SetBiomeProviderAdapterSpigot_1_17_1 implements SetBiomeProviderAdapter {

	@Override
	public boolean isCompatible() {
		return PaperLib.isVersion(17, 1);
	}

	@Override
	public void setBiomeProvider(WorldCreator worldCreator, String biomeProvider) {
		worldCreator.biomeProvider(biomeProvider);
	}

}
