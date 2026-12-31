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

import java.util.Optional;

public class DoubleOresListener extends ScenarioListener {

	@EventHandler
	public void onBlockBreak(BlockBreakEvent e) {
		if (e.isCancelled()) {
			return;
		}

		final Player player = e.getPlayer();
		final Block block = e.getBlock();

		if (getScenarioManager().getActiveBlockDropScenario(player, block) != Scenario.DOUBLE_ORES) {
			return;
		}

		Location loc = block.getLocation().add(0.5, 0, 0.5);
		Material type = block.getType();
		ItemStack drop = null;

		Optional<OreType> oreType = OreType.valueOf(type);

		if (oreType.isPresent()) {
			int xp = oreType.get().getXpPerBlock() * 2;
			int count = 2;

			if (OreType.isGold(type) && isEnabled(Scenario.DOUBLE_GOLD)) {
				count *= 2;
			}

			drop = oreType.get().getDrop().getStack(count);
			UhcItems.spawnExtraXp(loc,xp);
		}

		if (drop != null) {
			block.setType(Material.AIR);
			loc.getWorld().dropItem(loc, drop);
		}
	}

}
