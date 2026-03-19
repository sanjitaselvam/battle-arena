package arena.combatant;

import arena.action.Action;
import arena.engine.BattleContext;
import arena.strategy.EnemyActionStrategy;

/**
 * Abstract base for all enemy combatants.
 * Delegates action selection to an EnemyActionStrategy (DIP, OCP).
 */
public abstract class Enemy extends Combatant {

    private final EnemyActionStrategy actionStrategy;

    protected Enemy(String name, int hp, int attack, int defense, int speed,
                    EnemyActionStrategy actionStrategy) {
        super(name, hp, attack, defense, speed);
        this.actionStrategy = actionStrategy;
    }

    /**
     * Chooses an action using the injected strategy.
     * Enemy AI can be extended by swapping the strategy.
     */
    public Action chooseAction(BattleContext ctx) {
        return actionStrategy.chooseAction(this, ctx);
    }
}
