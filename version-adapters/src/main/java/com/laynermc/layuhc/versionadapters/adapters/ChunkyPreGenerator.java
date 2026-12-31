package com.laynermc.layuhc.versionadapters.adapters;

import java.util.concurrent.CompletableFuture;

import com.laynermc.layuhc.versionadapters.VersionAdapter;

public interface ChunkyPreGenerator extends VersionAdapter {

	/**
	 * Pre-generates an area of chunks within the given world.
	 *
	 * @param world the name of the world to pre-generate in
	 * @param size the size (apothem) of the pre-generation area
	 * @return a future which completes when all the chunks within the area have been generated
	 */
	CompletableFuture<Void> preGenerateChunks(String world, int size);

}
