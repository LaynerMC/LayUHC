package com.laynermc.layuhc.tasks;

import com.laynermc.layuhc.LayUHC;
import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.game.GameState;
import org.bukkit.Bukkit;


public class CheckRemainingPlayerTask implements Runnable{

	private final GameManager gameManager;

	public CheckRemainingPlayerTask(GameManager gameManager){
		this.gameManager = gameManager;
	}

	@Override
	public void run() {
		gameManager.getPlayerManager().checkIfRemainingPlayers();
		GameState state = gameManager.getGameState();

		if(state.equals(GameState.PLAYING) || state.equals(GameState.DEATHMATCH)) {
			Bukkit.getScheduler().runTaskLater(LayUHC.getPlugin(), this, 40);
		}
	}

}
