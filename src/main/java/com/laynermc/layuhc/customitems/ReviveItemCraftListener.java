package com.laynermc.layuhc.customitems;

import com.laynermc.layuhc.LayUHC;
import com.laynermc.layuhc.exceptions.UhcPlayerNotOnlineException;
import com.laynermc.layuhc.languages.Lang;
import com.laynermc.layuhc.players.PlayerManager;
import com.laynermc.layuhc.players.UhcPlayer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.List;

public class ReviveItemCraftListener implements Craft.OnCraftListener {

	private final PlayerManager playerManager;
	private final boolean reviveWithInventory;

	public ReviveItemCraftListener(PlayerManager playerManager, boolean reviveWithInventory) {
		this.playerManager = playerManager;
		this.reviveWithInventory = reviveWithInventory;
	}

	@Override
	public boolean onCraft(UhcPlayer uhcPlayer) {
		List<UhcPlayer> deadMembers = uhcPlayer.getTeam().getMembers(UhcPlayer::isDead);

		if (deadMembers.isEmpty()){
			uhcPlayer.sendMessage(Lang.ITEMS_REVIVE_ERROR);
			return true;
		}

		UhcPlayer revivePlayer = deadMembers.get(0);
		playerManager.revivePlayer(revivePlayer, reviveWithInventory);

		uhcPlayer.sendMessage(Lang.ITEMS_REVIVE_SUCCESS.replace("%player%", revivePlayer.getName()));

		Bukkit.getScheduler().runTask(LayUHC.getPlugin(), () -> {
			try {
				Player player = uhcPlayer.getPlayer();
				player.setItemOnCursor(null);
				player.closeInventory();
			}catch (UhcPlayerNotOnlineException ignored) {
				// Player logged out mid-craft? Ignoring
			}
		});

		return false;
	}

}
