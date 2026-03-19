package arena.strategy;

import arena.combatant.Combatant;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Orders combatants by speed (highest first).
 * Ties preserve the original insertion order (stable sort).
 */
public class SpeedBasedTurnOrder implements TurnOrderStrategy {

    @Override
    public List<Combatant> getTurnOrder(List<Combatant> combatants) {
        List<Combatant> living = new ArrayList<>();
        for (Combatant c : combatants) {
            if (c.isAlive()) living.add(c);
        }
        // Stable sort: equal speeds retain relative order.
        living.sort(Comparator.comparingInt(Combatant::getSpeed).reversed());
        return living;
    }
}
