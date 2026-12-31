package com.laynermc.layuhc.tasks;

import com.laynermc.layuhc.LayUHC;
import com.laynermc.layuhc.game.handlers.ScoreboardHandler;
import com.laynermc.layuhc.players.UhcPlayer;
import com.laynermc.layuhc.scoreboard.ScoreboardType;
import org.bukkit.Bukkit;

public class UpdateScoreboardTask implements Runnable {
	private static final long UPDATE_DELAY = 20L;

	private final ScoreboardHandler scoreboardHandler;

	private final UhcPlayer uhcPlayer;

	private ScoreboardType scoreboardType;

	public UpdateScoreboardTask(ScoreboardHandler scoreboardHandler, UhcPlayer uhcPlayer) {
		this.scoreboardHandler = scoreboardHandler;
		this.uhcPlayer = uhcPlayer;
	}

	@Override
	public void run() {
		if (!uhcPlayer.isOnline()) {
			return;
		}

		ScoreboardType newType = scoreboardHandler.getPlayerScoreboardType(uhcPlayer);

		if (scoreboardType != newType) {
			scoreboardType = newType;
			scoreboardHandler.resetObjective(uhcPlayer.getScoreboard(), scoreboardType);
			scoreboardHandler.updatePlayerOnTab(uhcPlayer);
		}

		scoreboardHandler.updatePlayerSidebar(uhcPlayer, scoreboardType);

		Bukkit.getScheduler().scheduleSyncDelayedTask(LayUHC.getPlugin(),this, UPDATE_DELAY);
	}

}
