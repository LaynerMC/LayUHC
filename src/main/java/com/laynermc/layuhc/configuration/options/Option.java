package com.laynermc.layuhc.configuration.options;

import org.bukkit.configuration.file.YamlConfiguration;

public interface Option<T> {
	T getValue(YamlConfiguration config);
}
