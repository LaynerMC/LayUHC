package com.laynermc.layuhc.versionadapters.spigot_1_12.adapters;

import org.bukkit.ChatColor;
import org.bukkit.scoreboard.Team;

import com.laynermc.layuhc.versionadapters.adapters.SetTeamColorAdapter;
import com.google.auto.service.AutoService;

import io.papermc.lib.PaperLib;

@AutoService(SetTeamColorAdapter.class)
public class SetTeamColorAdapterSpigot_1_12 implements SetTeamColorAdapter {

	@Override
	public boolean isCompatible() {
		return PaperLib.isVersion(12);
	}

	@Override
	public void setTeamColor(Team team, ChatColor color) {
		team.setColor(color);
	}

}
