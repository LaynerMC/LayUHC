package com.laynermc.layuhc.listeners;

import com.laynermc.layuhc.LayUHC;
import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.game.handlers.PlayerDeathHandler;
import com.laynermc.layuhc.players.PlayerState;
import com.laynermc.layuhc.players.PlayerManager;
import com.laynermc.layuhc.players.UhcPlayer;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerRespawnEvent;

public class PlayerDeathListener implements Listener {

	private final PlayerDeathHandler playerDeathHandler;

	public PlayerDeathListener(PlayerDeathHandler playerDeathHandler) {
		this.playerDeathHandler = playerDeathHandler;
	}

	@EventHandler(priority = EventPriority.HIGH)
	public void onPlayerDeath(PlayerDeathEvent event) {
		playerDeathHandler.handleOnlinePlayerDeath(event);
	}

	@EventHandler(priority = EventPriority.HIGHEST)
	public void onPlayerRespawn(PlayerRespawnEvent event){
		PlayerManager pm = GameManager.getGameManager().getPlayerManager();
		UhcPlayer uhcPlayer = pm.getUhcPlayer(event.getPlayer());

		if(uhcPlayer.getState().equals(PlayerState.DEAD)){
			Bukkit.getScheduler().runTaskLater(LayUHC.getPlugin(), () -> pm.setPlayerSpectateAtLobby(uhcPlayer), 1);
		}
	}

}
