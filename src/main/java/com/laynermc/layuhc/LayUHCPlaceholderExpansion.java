package com.laynermc.layuhc;

import org.bukkit.entity.Player;

import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.players.UhcPlayer;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class LayUHCPlaceholderExpansion extends PlaceholderExpansion {
	private final LayUHC plugin;

	public LayUHCPlaceholderExpansion(LayUHC plugin){
		this.plugin = plugin;
	}

	@Override
	public String getAuthor() {
		return plugin.getDescription().getAuthors().toString();
	}

	@Override
	public String getIdentifier() {
		return "layuhc";
	}

	@Override
	public String getVersion() {
		return plugin.getDescription().getVersion();
	}

	@Override
	public boolean persist() {
		return true;
	}

	@Override
	public String onPlaceholderRequest(Player player, String params) {
		if (player == null) {
			return null;
		}

		final GameManager gm = GameManager.getGameManager();

		String placeholder = "%" + params + "%";
		UhcPlayer uhcPlayer = gm.getPlayerManager().getUhcPlayer(player);
		String translatedPlaceholder = gm.getScoreboardManager().translatePlaceholders(placeholder, uhcPlayer, player);
		if (!translatedPlaceholder.equals(placeholder)) {
			return translatedPlaceholder;
		} else {
			return null; // Requested placeholder does not exist
		}

	}
}
