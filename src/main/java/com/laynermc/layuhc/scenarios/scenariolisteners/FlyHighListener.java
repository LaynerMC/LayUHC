package com.laynermc.layuhc.scenarios.scenariolisteners;

import com.laynermc.layuhc.events.UhcStartedEvent;
import com.laynermc.layuhc.exceptions.UhcPlayerNotOnlineException;
import com.laynermc.layuhc.scenarios.ScenarioListener;
import com.laynermc.layuhc.utils.UniversalMaterial;
import org.bukkit.event.EventHandler;

public class FlyHighListener extends ScenarioListener{

	@EventHandler
	public void onGameStart(UhcStartedEvent e){
		getPlayerManager().getOnlinePlayingPlayers().forEach(uhcPlayer -> {
			try{
				uhcPlayer.getPlayer().getInventory().addItem(UniversalMaterial.ELYTRA.getStack());
			} catch (UhcPlayerNotOnlineException ignored) {
				// Shouldn't happen
			}
		});
	}

}
