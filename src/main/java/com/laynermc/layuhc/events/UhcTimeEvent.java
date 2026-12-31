package com.laynermc.layuhc.events;

import com.laynermc.layuhc.players.UhcPlayer;

import java.util.Set;

public class UhcTimeEvent extends UhcEvent {

	/**
	 * Playing players
	 */
	private final Set<UhcPlayer> playingPlayers;

	/**
	 * Time played in seconds since beginning
	 */
	private final long totalTime;

	public UhcTimeEvent(Set<UhcPlayer> playingPlayers, long totalTime){
		this.playingPlayers = playingPlayers;
		this.totalTime = totalTime;
	}

	public Set<UhcPlayer> getPlayingPlayers() {
		return playingPlayers;
	}

	public long getTotalTime() {
		return totalTime;
	}

}