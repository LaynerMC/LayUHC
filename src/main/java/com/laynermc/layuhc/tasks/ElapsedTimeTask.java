package com.laynermc.layuhc.tasks;

import com.laynermc.layuhc.LayUHC;
import com.laynermc.layuhc.events.UhcTimeEvent;
import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.game.GameState;
import com.laynermc.layuhc.game.handlers.CustomEventHandler;
import com.laynermc.layuhc.players.UhcPlayer;
import org.bukkit.Bukkit;

import java.util.Set;

public class ElapsedTimeTask implements Runnable{

	private final GameManager gameManager;
	private final CustomEventHandler customEventHandler;
	private final ElapsedTimeTask task;

	public ElapsedTimeTask(GameManager gameManager, CustomEventHandler customEventHandler) {
		this.gameManager = gameManager;
		this.customEventHandler = customEventHandler;
		this.task = this;
	}

	@Override
	public void run() {

		long time = gameManager.getElapsedTime() + 1;
		gameManager.setElapsedTime(time);

		Set<UhcPlayer> playingPlayers = gameManager.getPlayerManager().getOnlinePlayingPlayers();

		// Call time event
		UhcTimeEvent event = new UhcTimeEvent(playingPlayers,time);
		Bukkit.getScheduler().runTask(LayUHC.getPlugin(), () -> Bukkit.getServer().getPluginManager().callEvent(event));

		customEventHandler.handleTimeEvent(playingPlayers, time);

		if(!gameManager.getGameState().equals(GameState.ENDED)){
			Bukkit.getScheduler().runTaskLater(LayUHC.getPlugin(), task, 20);
		}
	}

}
