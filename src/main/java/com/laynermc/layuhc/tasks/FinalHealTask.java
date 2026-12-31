package com.laynermc.layuhc.tasks;

import com.laynermc.layuhc.exceptions.UhcPlayerNotOnlineException;
import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.languages.Lang;
import com.laynermc.layuhc.players.PlayerManager;
import com.laynermc.layuhc.players.UhcPlayer;

public class FinalHealTask implements Runnable{

	private final GameManager gameManager;
	private final PlayerManager playerManager;

	public FinalHealTask(GameManager gameManager, PlayerManager playerManager){
		this.gameManager = gameManager;
		this.playerManager = playerManager;
	}

	@Override
	public void run() {
		for (UhcPlayer player : playerManager.getOnlinePlayingPlayers()){
			try {
				player.healFully();
			} catch (UhcPlayerNotOnlineException ignored) {
				// Should not happen
			}
		}

		gameManager.broadcastInfoMessage(Lang.GAME_FINAL_HEAL);
	}

}
