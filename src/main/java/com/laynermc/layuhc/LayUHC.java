package com.laynermc.layuhc;

import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.laynermc.layuhc.configuration.MainConfig;
import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.utils.PluginForwardingHandler;
import com.laynermc.layuhc.versionadapters.VersionAdapterLoader;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import net.zerodind.uhccore.nms.CreateNmsAdapterException;
import net.zerodind.uhccore.nms.NmsAdapter;
import net.zerodind.uhccore.nms.NmsAdapterFactory;

public class LayUHC extends JavaPlugin{

	private static final Logger LOGGER = Logger.getLogger(LayUHC.class.getCanonicalName());

	private static LayUHC pl;
	private static Optional<NmsAdapter> nmsAdapter;
	private static VersionAdapterLoader versionAdapterLoader;
	private Logger forwardingLogger;
	private GameManager gameManager;

	@Override
	public void onEnable(){
		pl = this;
		forwardingLogger = PluginForwardingHandler.createForwardingLogger(this);
		gameManager = new GameManager();

		gameManager.loadConfig();
		loadNmsAdapter();
		versionAdapterLoader = VersionAdapterLoader.loadAll(getClassLoader());
		if (gameManager.getConfig().get(MainConfig.ENABLE_UHC)) {
			Bukkit.getScheduler().runTaskLater(this, () -> gameManager.loadNewGame(), 1);
			if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
				new LayUHCPlaceholderExpansion(pl).register();
			}
		} else {
			LOGGER.warning("NOTE: UHC is disabled, by the enable-uhc option in plugins/LayUHC/config.yml");
		}
	}

	private void loadNmsAdapter() {
		try {
			final NmsAdapter adapter = NmsAdapterFactory.create();
			LOGGER.config(() -> "Loaded NMS adapter: " + adapter.getClass().getName());
			nmsAdapter = Optional.of(adapter);
		} catch (CreateNmsAdapterException e) {
			LOGGER.log(Level.CONFIG, "Unable to create NMS adapter", e);
			nmsAdapter = Optional.empty();
		}
	}

	public static LayUHC getPlugin(){
		return pl;
	}

	public Logger getForwardingLogger() {
		return forwardingLogger;
	}

	public static Optional<NmsAdapter> getNmsAdapter() {
		return nmsAdapter;
	}

	public static VersionAdapterLoader getVersionAdapterLoader() {
		return versionAdapterLoader;
	}

}
