package com.laynermc.layuhc.scoreboard.placeholders;

import com.laynermc.layuhc.game.GameManager;
import com.laynermc.layuhc.players.UhcPlayer;
import com.laynermc.layuhc.scenarios.Scenario;
import com.laynermc.layuhc.scenarios.ScenarioManager;
import com.laynermc.layuhc.scoreboard.Placeholder;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ScenariosPlaceholder extends Placeholder {

	private final Map<UUID, Integer> lastShownScenario;

	public ScenariosPlaceholder(){
		super("scenarios");
		lastShownScenario = new HashMap<>();
	}

	@Override
	public String getReplacement(UhcPlayer uhcPlayer, Player player, String placeholder){
		ScenarioManager scenarioManager = GameManager.getGameManager().getScenarioManager();

		if (scenarioManager.getEnabledScenarios().isEmpty()){
			return "-";
		}

		Scenario[] activeScenarios = scenarioManager.getEnabledScenarios().toArray(new Scenario[0]);

		int showScenario = lastShownScenario.getOrDefault(player.getUniqueId(), -1) + 1;
		if (showScenario >= activeScenarios.length){
			showScenario = 0;
		}
		lastShownScenario.put(player.getUniqueId(), showScenario);
		return activeScenarios[showScenario].getInfo().getName();
	}

}
