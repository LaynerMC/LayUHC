package com.laynermc.layuhc.scenarios.scenariolisteners;

import com.laynermc.layuhc.LayUHC;
import com.laynermc.layuhc.events.UhcStartedEvent;
import com.laynermc.layuhc.exceptions.UhcPlayerNotOnlineException;
import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.game.GameState;
import com.laynermc.layuhc.languages.Lang;
import com.laynermc.layuhc.players.PlayerState;
import com.laynermc.layuhc.players.UhcPlayer;
import com.laynermc.layuhc.scenarios.Option;
import com.laynermc.layuhc.scenarios.ScenarioListener;
import com.laynermc.layuhc.utils.TimeUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;

public class SkyHighListener extends ScenarioListener{

	private int taskId;
	@Option(key = "time-before-start")
	private long delay = 60*30;
	@Option(key = "time-between-damage")
	private long period = 30;
	@Option(key = "y-layer")
	private int yLayer = 120;

	public SkyHighListener(){
		taskId = -1;
	}

	@EventHandler
	public void onGameStarted(UhcStartedEvent e){
		taskId = Bukkit.getScheduler().scheduleSyncDelayedTask(LayUHC.getPlugin(), new SkyHighTask(this), delay*TimeUtils.SECOND_TICKS);
	}

	@Override
	public void onEnable() {
		// start task
		if (getGameManager().getGameState() == GameState.PLAYING ||
				getGameManager().getGameState() == GameState.DEATHMATCH){
			long timeUntilFirstRun = delay - GameManager.getGameManager().getElapsedTime();
			if (timeUntilFirstRun < 0){
				timeUntilFirstRun = 0;
			}
			taskId = Bukkit.getScheduler().scheduleSyncDelayedTask(LayUHC.getPlugin(), new SkyHighTask(this), timeUntilFirstRun*TimeUtils.SECOND_TICKS);
		}
	}

	@Override
	public void onDisable() {
		// stop task
		if (taskId != -1) {
			Bukkit.getScheduler().cancelTask(taskId);
		}
	}

	public static class SkyHighTask implements Runnable{

		private final SkyHighListener listener;

		public SkyHighTask(SkyHighListener listener){
			this.listener = listener;
		}

		@Override
		public void run() {
			// damage players
			for (UhcPlayer uhcPlayer : GameManager.getGameManager().getPlayerManager().getOnlinePlayingPlayers()){
				if (uhcPlayer.getState() == PlayerState.PLAYING) {
					try {
						Player player = uhcPlayer.getPlayer();
						if (player.getLocation().getBlockY() < listener.yLayer) {
							player.sendMessage(Lang.SCENARIO_SKYHIGH_DAMAGE);
							UhcPlayer.damageIrreducible(player, 1);
						}
					} catch (UhcPlayerNotOnlineException ignored) {
						// Shouldn't happen
					}
				}
			}
			listener.taskId = Bukkit.getScheduler().scheduleSyncDelayedTask(LayUHC.getPlugin(), this, listener.period*TimeUtils.SECOND_TICKS);
		}

	}

}
