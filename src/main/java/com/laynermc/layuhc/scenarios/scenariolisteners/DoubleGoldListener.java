package com.laynermc.layuhc.scenarios.scenariolisteners;

import com.laynermc.layuhc.customitems.UhcItems;
import com.laynermc.layuhc.scenarios.Scenario;
import com.laynermc.layuhc.scenarios.ScenarioListener;
import com.laynermc.layuhc.utils.OreType;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

public class DoubleGoldListener extends ScenarioListener{

	@EventHandler
	public void onBlockBreak(BlockBreakEvent e) {
		if (e.isCancelled()) {
			return;
		}

		final Player player = e.getPlayer();
		final Block block = e.getBlock();

		if (getScenarioManager().getActiveBlockDropScenario(player, block) != Scenario.DOUBLE_GOLD) {
			return;
		}

		Location loc = block.getLocation().add(0.5, 0, 0.5);

		if (OreType.isGold(block.getType())){
			block.setType(Material.AIR);
			loc.getWorld().dropItem(loc,new ItemStack(Material.GOLD_INGOT, 2));
			UhcItems.spawnExtraXp(loc,6);
		}
	}

}
