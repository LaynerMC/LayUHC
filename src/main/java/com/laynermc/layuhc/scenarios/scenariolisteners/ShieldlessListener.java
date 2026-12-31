package com.laynermc.layuhc.scenarios.scenariolisteners;

import com.laynermc.layuhc.languages.Lang;
import com.laynermc.layuhc.scenarios.ScenarioListener;
import com.laynermc.layuhc.utils.UniversalMaterial;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.inventory.ItemStack;

public class ShieldlessListener extends ScenarioListener {

	@EventHandler
	public void onCraftItem(CraftItemEvent e) {
		if (e.isCancelled()) {
			return;
		}

		ItemStack item = e.getCurrentItem();

		if (item.getType() != Material.AIR && item.getType() == UniversalMaterial.SHIELD.getType()){
			e.getWhoClicked().sendMessage(Lang.SCENARIO_SHIELDLESS_ERROR);
			e.setCancelled(true);
		}
	}

}
