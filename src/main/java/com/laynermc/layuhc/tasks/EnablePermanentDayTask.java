package com.laynermc.layuhc.tasks;

import com.laynermc.layuhc.maploader.MapLoader;
import com.laynermc.layuhc.utils.VersionUtils;
import org.bukkit.World;

public class EnablePermanentDayTask implements Runnable {

	private final MapLoader mapLoader;

	public EnablePermanentDayTask(MapLoader mapLoader) {
		this.mapLoader = mapLoader;
	}

	@Override
	public void run() {
		World overWorld = mapLoader.getUhcWorld(World.Environment.NORMAL);
		VersionUtils.getVersionUtils().setGameRuleValue(overWorld, MapLoader.DO_DAYLIGHT_CYCLE, false);
		overWorld.setTime(6000);
	}

}
