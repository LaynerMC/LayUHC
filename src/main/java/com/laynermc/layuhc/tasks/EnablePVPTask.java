package com.laynermc.layuhc.tasks;

import com.laynermc.layuhc.LayUHC;
import com.laynermc.layuhc.configuration.MainConfig;
import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.game.GameState;
import com.laynermc.layuhc.languages.Lang;
import com.laynermc.layuhc.utils.UniversalSound;
import org.bukkit.Bukkit;

public class EnablePVPTask implements Runnable{

	private final GameManager gameManager;
	private int timeBeforePvp;

	public EnablePVPTask(GameManager gameManager){
		this.gameManager = gameManager;
		timeBeforePvp = gameManager.getConfig().get(MainConfig.TIME_BEFORE_PVP);
	}

	@Override
	public void run() {
		if(!gameManager.getGameState().equals(GameState.PLAYING)) {
			return; // Stop task
		}

		if(timeBeforePvp == 0){
			GameManager.getGameManager().setPvp(true);
			GameManager.getGameManager().broadcastInfoMessage(Lang.PVP_ENABLED);
			GameManager.getGameManager().getPlayerManager().playSoundToAll(UniversalSound.WITHER_SPAWN.getSound());
			return; // Stop task
		}

		if(timeBeforePvp <= 10 || (timeBeforePvp < 60*5 && timeBeforePvp%60 == 0) || timeBeforePvp%(60*5) == 0){
			if(timeBeforePvp%60 == 0) {
				gameManager.broadcastInfoMessage(Lang.PVP_START_IN + " " + (timeBeforePvp / 60) + "m");
			}else{
				gameManager.broadcastInfoMessage(Lang.PVP_START_IN + " " + timeBeforePvp + "s");
			}

			gameManager.getPlayerManager().playSoundToAll(UniversalSound.CLICK.getSound());
		}

		if(timeBeforePvp >= 20){
			timeBeforePvp -= 10;
			Bukkit.getScheduler().runTaskLater(LayUHC.getPlugin(), this,200);
		}else{
			timeBeforePvp --;
			Bukkit.getScheduler().runTaskLater(LayUHC.getPlugin(), this,20);
		}

	}

}
