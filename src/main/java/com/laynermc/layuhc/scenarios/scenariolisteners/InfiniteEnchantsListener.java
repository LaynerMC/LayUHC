package com.laynermc.layuhc.scenarios.scenariolisteners;

import com.laynermc.layuhc.events.UhcStartedEvent;
import com.laynermc.layuhc.exceptions.UhcPlayerNotOnlineException;
import com.laynermc.layuhc.players.UhcPlayer;
import com.laynermc.layuhc.scenarios.ScenarioListener;
import com.laynermc.layuhc.utils.UniversalMaterial;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;

public class InfiniteEnchantsListener extends ScenarioListener{

	@EventHandler
	public void onGameStarted(UhcStartedEvent e){
		ItemStack enchantingTables = UniversalMaterial.ENCHANTING_TABLE.getStack(64);
		ItemStack anvils = new ItemStack(Material.ANVIL, 64);
		ItemStack lapisBlocks = new ItemStack(Material.LAPIS_BLOCK, 64);

		for (UhcPlayer uhcPlayer : e.getPlayerManager().getOnlinePlayingPlayers()){
			try {
				Player player = uhcPlayer.getPlayer();
				player.getInventory().addItem(enchantingTables, anvils, lapisBlocks);
				player.setLevel(Integer.MAX_VALUE);
			} catch (UhcPlayerNotOnlineException ignored) {
				// Shouldn't happen
			}
		}
	}

}
