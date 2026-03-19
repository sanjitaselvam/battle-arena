package arena.strategy;

import arena.combatant.Combatant;

import java.util.List;

/**
 * Strategy interface for determining the order combatants act each round.
 * OCP: Alternative ordering (e.g. random, initiative-based) can be plugged in
 *      without modifying BattleEngine.
 */
public interface TurnOrderStrategy {

    /**
     * Returns the ordered list of combatants for the current round.
     * Only living combatants should be included.
     *
     * @param combatants all combatants currently in battle (living and dead)
     * @return ordered list of living combatants for this round
     */
    List<Combatant> getTurnOrder(List<Combatant> combatants);
}
