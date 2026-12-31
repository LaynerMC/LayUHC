package com.laynermc.layuhc.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import com.laynermc.layuhc.tasks.PreStartTask;

public class StartCommandExecutor implements CommandExecutor{

	@Override
	public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
		sender.sendMessage(ChatColor.GREEN + "[LayUHC] Force starting has toggled!");
		PreStartTask.toggleForce();
		return true;
	}

}
