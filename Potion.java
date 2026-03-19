package arena.item;

import arena.combatant.Combatant;
import arena.engine.BattleContext;

/**
 * Single-use item: restores 100 HP to the user, capped at maxHp.
 * SRP: Only responsible for healing.
 */
public class Potion implements Item {

    private static final int HEAL_AMOUNT = 100;

    @Override
    public void use(Combatant user, BattleContext ctx) {
        int restored = user.heal(HEAL_AMOUNT);
        ctx.setLastActionLog(String.format("%s uses Potion — healed %d HP (HP: %d/%d)",
                user.getName(), restored, user.getHp(), user.getMaxHp()));
    }

    @Override
    public String getName() {
        return "Potion";
    }

    @Override
    public String getDescription() {
        return "Restore 100 HP (capped at max HP)";
    }
}
