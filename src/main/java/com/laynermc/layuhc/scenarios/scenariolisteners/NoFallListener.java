package com.laynermc.layuhc.scenarios.scenariolisteners;

import com.laynermc.layuhc.scenarios.ScenarioListener;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageEvent;

public class NoFallListener extends ScenarioListener{

	@EventHandler
	public void onPlayerDamage(EntityDamageEvent e) {
		if (e.isCancelled()) {
			return;
		}

		if (e.getEntity() instanceof Player) {

			if (e.getCause().equals(EntityDamageEvent.DamageCause.FALL)) {
				e.setCancelled(true);
			}

		}
	}

}
