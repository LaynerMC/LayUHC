package com.laynermc.layuhc.tasks;

import com.laynermc.layuhc.LayUHC;
import com.laynermc.layuhc.exceptions.UhcPlayerNotOnlineException;
import com.laynermc.layuhc.languages.Lang;
import com.laynermc.layuhc.players.PlayerManager;
import com.laynermc.layuhc.players.UhcPlayer;
import com.laynermc.layuhc.utils.TimeUtils;
import com.laynermc.layuhc.utils.UniversalSound;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class TimeBeforeSendBungeeTask implements Runnable{

	private final PlayerManager playerManager;
	private final UhcPlayer uhcPlayer;
	private int remainingTime;

	public TimeBeforeSendBungeeTask(PlayerManager playerManager, UhcPlayer uhcPlayer, int remainingTime){
		this.playerManager = playerManager;
		this.uhcPlayer = uhcPlayer;
		this.remainingTime = remainingTime;
	}

	@Override
	public void run() {
		remainingTime--;

		Player player;
		try {
			player = uhcPlayer.getPlayer();

			if(remainingTime <=10 || remainingTime%10 == 0){
				player.sendMessage(Lang.PLAYERS_SEND_BUNGEE.replace("%time%",TimeUtils.getFormattedTime(remainingTime)));
				playerManager.playSoundTo(uhcPlayer, UniversalSound.CLICK.getSound());
			}

			if(remainingTime <= 0){
				playerManager.sendPlayerToBungeeServer(player);
			}

		} catch (UhcPlayerNotOnlineException ignored) {
			// nothing to do for offline players
		}

		if(remainingTime > 0){
			Bukkit.getScheduler().runTaskLater(LayUHC.getPlugin(), this, 20);
		}
	}

}
