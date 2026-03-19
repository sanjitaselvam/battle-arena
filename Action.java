package arena.action;

import arena.combatant.Combatant;
import arena.engine.BattleContext;

/**
 * Represents any action a combatant can perform on their turn.
 * OCP: New actions added without modifying BattleEngine.
 * ISP: Only execute() is required of all actions.
 */
public interface Action {

    /**
     * Executes this action.
     *
     * @param actor  the combatant performing the action
     * @param target the primary target (may be null for AOE or self-targeted actions)
     * @param ctx    the current battle context
     * @return a human-readable log message describing what happened
     */
    String execute(Combatant actor, Combatant target, BattleContext ctx);

    /** Display name shown in menus. */
    String getName();
}
