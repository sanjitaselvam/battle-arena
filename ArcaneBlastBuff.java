package arena.effect;

import arena.combatant.Combatant;

/**
 * Permanently (for the level) increases the Wizard's attack by 10
 * for each enemy defeated by Arcane Blast.
 * This effect does not expire during the level.
 */
public class ArcaneBlastBuff implements StatusEffect {

    private final int attackBonus;
    private boolean applied = false;

    public ArcaneBlastBuff(int killCount) {
        this.attackBonus = killCount * 10;
    }

    /** Applies the attack bonus to the combatant once. */
    public void apply(Combatant combatant) {
        if (!applied) {
            combatant.setAttack(combatant.getAttack() + attackBonus);
            applied = true;
        }
    }

    @Override
    public void onTurnStart(Combatant combatant) {
        // No per-turn behaviour.
    }

    @Override
    public void tick() {
        // Does not tick down — lasts until end of level.
    }

    @Override
    public boolean isExpired() {
        return false; // Never expires mid-level.
    }

    @Override
    public String getName() {
        return "Arcane Blast Buff (+" + attackBonus + " ATK)";
    }

    public int getAttackBonus() {
        return attackBonus;
    }
}
