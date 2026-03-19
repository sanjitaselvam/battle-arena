package arena.item;

import arena.combatant.Combatant;
import arena.effect.SmokeBombEffect;
import arena.engine.BattleContext;

/**
 * Single-use item: enemy attacks deal 0 damage for the current and next turn.
 * Applies a SmokeBombEffect to the user, which BattleEngine checks before applying damage.
 * SRP: Only responsible for applying the smoke bomb protection effect.
 */
public class SmokeBomb implements Item {

    @Override
    public void use(Combatant user, BattleContext ctx) {
        user.addEffect(new SmokeBombEffect());
        ctx.setLastActionLog(String.format(
                "%s uses Smoke Bomb! Enemy attacks deal 0 damage this turn and next.",
                user.getName()));
    }

    @Override
    public String getName() {
        return "Smoke Bomb";
    }

    @Override
    public String getDescription() {
        return "Enemy attacks deal 0 damage for 2 turns";
    }
}
