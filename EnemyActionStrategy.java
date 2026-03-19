package arena.strategy;

import arena.action.Action;
import arena.combatant.Enemy;
import arena.engine.BattleContext;

/**
 * Strategy interface for enemy AI decision-making.
 * OCP: New AI behaviours can be added without modifying Enemy or BattleEngine.
 * DIP: Enemy depends on this abstraction, not a concrete AI class.
 */
public interface EnemyActionStrategy {

    /**
     * Chooses the action this enemy will perform on its turn.
     *
     * @param enemy the enemy taking the turn
     * @param ctx   the current battle context
     * @return the chosen Action
     */
    Action chooseAction(Enemy enemy, BattleContext ctx);
}
