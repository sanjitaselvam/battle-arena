package arena.action;

import arena.combatant.Combatant;
import arena.effect.StunEffect;
import arena.engine.BattleContext;

/**
 * Warrior special skill: deals BasicAttack damage and applies a 2-turn stun.
 * The stun prevents the target from acting for the current and next turn.
 * SRP: Only responsible for Shield Bash logic.
 */
public class ShieldBashAction implements Action {

    @Override
    public String execute(Combatant actor, Combatant target, BattleContext ctx) {
        int damage = target.receiveDamage(actor.getAttack());
        String result = String.format("%s uses Shield Bash on %s → %d damage (HP: %d/%d)",
                actor.getName(), target.getName(), damage,
                target.getHp(), target.getMaxHp());
        if (!target.isAlive()) {
            result += " ✗ ELIMINATED";
        } else {
            target.addEffect(new StunEffect());
            result += " | " + target.getName() + " is STUNNED for 2 turns!";
        }
        return result;
    }

    @Override
    public String getName() {
        return "Shield Bash";
    }
}
