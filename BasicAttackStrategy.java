package arena.strategy;

import arena.action.Action;
import arena.action.BasicAttackAction;
import arena.combatant.Enemy;
import arena.engine.BattleContext;

/**
 * Default enemy AI: always performs BasicAttack.
 * Swap this class for smarter AI without touching Enemy or BattleEngine.
 */
public class BasicAttackStrategy implements EnemyActionStrategy {

    @Override
    public Action chooseAction(Enemy enemy, BattleContext ctx) {
        return new BasicAttackAction();
    }
}
