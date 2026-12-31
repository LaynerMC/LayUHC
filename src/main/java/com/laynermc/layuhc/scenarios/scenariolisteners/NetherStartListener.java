package com.laynermc.layuhc.scenarios.scenariolisteners;

import com.laynermc.layuhc.configuration.MainConfig;
import com.laynermc.layuhc.events.UhcPreTeleportEvent;
import com.laynermc.layuhc.players.UhcTeam;
import com.laynermc.layuhc.scenarios.Scenario;
import com.laynermc.layuhc.scenarios.ScenarioListener;
import com.laynermc.layuhc.utils.LocationUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.event.EventHandler;

public class NetherStartListener extends ScenarioListener{

	@Override
	public void onEnable(){
		if (!getConfiguration().get(MainConfig.ENABLE_NETHER)){
			Bukkit.broadcastMessage(ChatColor.RED + "[LayUHC] For NetherStart the nether needs to be enabled first!");
			getScenarioManager().disableScenario(Scenario.NETHER_START);
		}
	}

	@EventHandler
	public void onPreTeleport(UhcPreTeleportEvent e){
		World nether = getGameManager().getMapLoader().getUhcWorld(World.Environment.NETHER);
		int maxDistance = (int) (nether.getWorldBorder().getSize() / 2);

		for(UhcTeam team : getPlayerManager().listUhcTeams()){
			Location newLoc = LocationUtils.getRandomSpawnLocation(nether, maxDistance);
			team.setStartingLocation(newLoc);
		}
	}

}
