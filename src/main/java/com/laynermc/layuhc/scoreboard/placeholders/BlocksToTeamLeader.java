package com.laynermc.layuhc.scoreboard.placeholders;

import com.laynermc.layuhc.exceptions.UhcPlayerNotOnlineException;
import com.laynermc.layuhc.players.UhcPlayer;
import com.laynermc.layuhc.scoreboard.Placeholder;
import org.bukkit.entity.Player;

public class BlocksToTeamLeader extends Placeholder {

	public BlocksToTeamLeader(){
		super("blocksToTeamLeader");
	}

	@Override
	public String getReplacement(UhcPlayer uhcPlayer, Player player, String placeholder){
		if (uhcPlayer.getTeam().getMembers().size() == 1){
			return "0";
		}

		UhcPlayer teamMember = uhcPlayer.getTeam().getLeader();

		try {
			int distance = ((Double) teamMember.getPlayer().getLocation().distance(player.getLocation())).intValue();
			return String.valueOf(distance);
		} catch (UhcPlayerNotOnlineException ignored) {
			return "?";
		}
	}

}
