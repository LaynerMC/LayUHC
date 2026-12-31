package com.laynermc.layuhc.listeners;

import com.laynermc.layuhc.configuration.MainConfig;
import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.maploader.CaveOresOnlyPopulator;
import com.laynermc.layuhc.maploader.SugarCanePopulator;
import com.laynermc.layuhc.maploader.VeinGeneratorPopulator;

import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.WorldInitEvent;

public class WorldListener implements Listener{

	@EventHandler
	public void onWorldInit(WorldInitEvent e){
		World world = e.getWorld();
		GameManager gm = GameManager.getGameManager();
		MainConfig cfg = gm.getConfig();

		String overworldUuid = gm.getMapLoader().getUhcWorldUuid(World.Environment.NORMAL);

		if (world.getName().equals(overworldUuid) && cfg.get(MainConfig.ENABLE_GENERATE_SUGARCANE)){
			world.getPopulators().add(new SugarCanePopulator(cfg.get(MainConfig.GENERATE_SUGARCANE_PERCENTAGE)));
		}
		if (world.getName().equals(overworldUuid) && cfg.get(MainConfig.ENABLE_GENERATE_VEINS)) {
			world.getPopulators().add(new VeinGeneratorPopulator(cfg.get(MainConfig.GENERATE_VEINS)));
		}
		if (world.getName().equals(overworldUuid) && cfg.get(MainConfig.CAVE_ORES_ONLY)){
			world.getPopulators().add(new CaveOresOnlyPopulator());
		}
	}

}
