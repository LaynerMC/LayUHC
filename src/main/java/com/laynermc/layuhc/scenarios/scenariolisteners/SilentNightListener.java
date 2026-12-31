package com.laynermc.layuhc.scenarios.scenariolisteners;

import com.laynermc.layuhc.configuration.Dependencies;
import com.laynermc.layuhc.events.UhcTimeEvent;
import com.laynermc.layuhc.exceptions.UhcPlayerNotOnlineException;
import com.laynermc.layuhc.languages.Lang;
import com.laynermc.layuhc.players.PlayerState;
import com.laynermc.layuhc.players.UhcPlayer;
import com.laynermc.layuhc.scenarios.Scenario;
import com.laynermc.layuhc.scenarios.ScenarioListener;
import com.laynermc.layuhc.utils.ProtocolUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class SilentNightListener extends ScenarioListener{

	private boolean nightMode;

	public SilentNightListener(){
		nightMode = false;
	}

	@Override
	public void onEnable() {
		// Disable Anonymous when enabled.
		if (isEnabled(Scenario.ANONYMOUS)){
			getScenarioManager().disableScenario(Scenario.ANONYMOUS);
		}

		// Check for ProtocolLib
		if (!Dependencies.getProtocolLibLoaded()){
			Bukkit.broadcastMessage(ChatColor.RED + "[LayUHC] For Silent Night ProtocolLib needs to be installed!");
			getScenarioManager().disableScenario(Scenario.SILENT_NIGHT);
		}
	}

	@EventHandler
	public void onUhcTime(UhcTimeEvent e){
		boolean night = isNight();

		// Same mode
		if (nightMode == night){
			return;
		}

		// Change mode
		nightMode = night;
		setMode(nightMode);
	}

	@EventHandler (priority = EventPriority.LOW)
	public void onPlayerDeath(PlayerDeathEvent e){
		if (nightMode){
			e.setDeathMessage(null);
		}
	}

	@EventHandler (priority = EventPriority.LOW)
	public void onPlayerJoin(PlayerJoinEvent e){
		if (nightMode){
			e.setJoinMessage(null);

			UhcPlayer uhcPlayer = getPlayerManager().getUhcPlayer(e.getPlayer());

			if (uhcPlayer.getState() == PlayerState.PLAYING){
				ProtocolUtils.setPlayerHeaderFooter(e.getPlayer(), getTabHeader(true), "");
			}
		}
	}

	@EventHandler (priority = EventPriority.LOW)
	public void onPlayerQuit(PlayerQuitEvent e){
		if (nightMode){
			e.setQuitMessage(null);
		}
	}

	@EventHandler (priority = EventPriority.HIGH)
	public void onPlayerChat(AsyncPlayerChatEvent e){
		if (e.isCancelled()) {
			return;
		}

		if (nightMode) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(Lang.SCENARIO_SILENTNIGHT_ERROR);
		}
	}

	public boolean isNightMode() {
		return nightMode;
	}

	private void setMode(boolean night){
		if (night){
			getScenarioManager().enableScenario(Scenario.ANONYMOUS);
		}else{
			getScenarioManager().disableScenario(Scenario.ANONYMOUS);
		}

		String tabHeader = getTabHeader(night);
		for (UhcPlayer uhcPlayer : getPlayerManager().getOnlinePlayingPlayers()){
			try {
				ProtocolUtils.setPlayerHeaderFooter(uhcPlayer.getPlayer(), tabHeader, "");
			} catch (UhcPlayerNotOnlineException ignored) {
				// Shouldn't happen
			}
		}
	}

	private String getTabHeader(boolean night){
		if (night){
			StringBuilder sb = new StringBuilder(Lang.SCENARIO_SILENTNIGHT_ERROR);
			for (int i = 0; i < 100; i++) {
				sb.append('\n');
				sb.append(" ");
			}
			return sb.toString();
		}
		return "";
	}

	private boolean isNight(){
		long time = getGameManager().getMapLoader().getUhcWorld(World.Environment.NORMAL).getTime();
		return time > 12000;
	}

}
