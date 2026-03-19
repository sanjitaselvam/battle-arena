package arena.action;

import arena.combatant.Combatant;
import arena.engine.BattleContext;

/**
 * Deals damage to a single target.
 * Damage = max(0, attacker.attack - target.defense).
 * SRP: Only responsible for computing and applying basic attack damage.
 */
public class BasicAttackAction implements Action {

    @Override
    public String execute(Combatant actor, Combatant target, BattleContext ctx) {
        int damage = target.receiveDamage(actor.getAttack());
        String result = String.format("%s uses Basic Attack on %s → %d damage (HP: %d/%d)",
                actor.getName(), target.getName(), damage,
                target.getHp(), target.getMaxHp());
        if (!target.isAlive()) {
            result += " ✗ ELIMINATED";
        }
        return result;
    }

    @Override
    public String getName() {
        return "Basic Attack";
    }
}
