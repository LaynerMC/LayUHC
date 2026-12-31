package com.laynermc.layuhc.versionadapters.adapters;

import org.bukkit.World;

import com.laynermc.layuhc.versionadapters.VersionAdapter;

public interface GetWorldMinHeightAdapter extends VersionAdapter {

	/**
	 * Gets the (inclusive) minimum height of the world.
	 *
	 * @param world the world
	 * @return the minimum height of the world
	 */
	int getWorldMinHeight(World world);

}
