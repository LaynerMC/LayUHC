package com.laynermc.layuhc.tasks;

import com.laynermc.layuhc.LayUHC;
import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.game.GameState;
import com.laynermc.layuhc.game.handlers.DeathmatchHandler;
import com.laynermc.layuhc.languages.Lang;
import com.laynermc.layuhc.utils.TimeUtils;
import com.laynermc.layuhc.utils.UniversalSound;
import org.bukkit.Bukkit;

public class TimeBeforeDeathmatchTask implements Runnable{

	private final GameManager gameManager;
	private final DeathmatchHandler deathmatchHandler;

	public TimeBeforeDeathmatchTask(GameManager gameManager, DeathmatchHandler deathmatchHandler) {
		this.gameManager = gameManager;
		this.deathmatchHandler = deathmatchHandler;
	}

	@Override
	public void run() {
		long remainingTime = gameManager.getRemainingTime();

		remainingTime--;
		gameManager.setRemainingTime(remainingTime);

		if(0 < remainingTime && remainingTime <= 60 && (remainingTime%10 == 0 || remainingTime <= 10)){
			gameManager.broadcastInfoMessage(Lang.GAME_STARTING_DEATHMATCH_IN.replace("%time%", Long.toString(remainingTime)));
			gameManager.getPlayerManager().playSoundToAll(UniversalSound.CLICK.getSound());
		}

		if (remainingTime == 0){
			deathmatchHandler.startDeathmatch();
		}else if(remainingTime > 0 && gameManager.getGameState() == GameState.PLAYING) {
			Bukkit.getScheduler().runTaskLater(LayUHC.getPlugin(), this, TimeUtils.SECOND_TICKS);
		}
	}

}
