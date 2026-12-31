package com.laynermc.layuhc.events;

import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.players.PlayerManager;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public abstract class UhcEvent extends Event{

	private static HandlerList handlers;

	static{
		handlers = new HandlerList();
	}

	@Override
	public HandlerList getHandlers(){
		return handlers;
	}

	public static HandlerList getHandlerList() {
		return handlers;
	}

	public GameManager getGameManager(){
		return GameManager.getGameManager();
	}

	public PlayerManager getPlayerManager(){
		return getGameManager().getPlayerManager();
	}

}
