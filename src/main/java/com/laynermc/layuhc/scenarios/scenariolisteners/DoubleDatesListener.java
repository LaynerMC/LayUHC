package com.laynermc.layuhc.scenarios.scenariolisteners;

import com.laynermc.layuhc.events.UhcStartingEvent;
import com.laynermc.layuhc.players.UhcTeam;
import com.laynermc.layuhc.scenarios.ScenarioListener;
import com.laynermc.layuhc.utils.RandomUtils;
import org.bukkit.event.EventHandler;

import java.util.ArrayList;
import java.util.List;

public class DoubleDatesListener extends ScenarioListener{

	@EventHandler
	public void onGameStateChanged(UhcStartingEvent e){
		List<UhcTeam> teams = getTeamManager().getUhcTeams();
		teams.removeIf(UhcTeam::isSpectating);

		// Only 1-3 teams so don't match as this would be unfair
		if (teams.size() < 4) {
			return;
		}

		// Match teams
		UhcTeam firstTeam;
		while (teams.size() > 1){
			firstTeam = teams.get(0);
			teams.remove(firstTeam);

			// Find random team to match with
			int i = RandomUtils.randomInteger(0, teams.size()-1);
			UhcTeam matchTeam = teams.get(i);
			teams.remove(matchTeam);

			matchTeams(firstTeam, matchTeam);
		}
	}

	private void matchTeams(UhcTeam team1, UhcTeam team2){
		// Teams are updated on the tab list by UpdateScoreboardTask once the game starts
		// Copy the member list to avoid ConcurrentModificationException
		new ArrayList<>(team2.getMembers()).forEach(member -> member.setTeam(team1));
	}

}
