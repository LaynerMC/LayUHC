package com.laynermc.layuhc.scenarios.scenariolisteners;

import com.laynermc.layuhc.scenarios.ScenarioListener;
import com.laynermc.layuhc.utils.OreType;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockBreakEvent;

public class GoldLessListener extends ScenarioListener{

	@EventHandler (priority = EventPriority.LOW)
	public void onBlockBreak(BlockBreakEvent e){
		if (e.isCancelled()) {
			return;
		}

		if (OreType.isGold(e.getBlock().getType())){
			e.getBlock().setType(Material.AIR);
		}

	}

}
