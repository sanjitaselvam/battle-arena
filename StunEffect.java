package arena.effect;

import arena.combatant.Combatant;

/**
 * Prevents the affected combatant from taking actions for the current
 * turn and the next turn (duration = 2 turns).
 */
public class StunEffect implements StatusEffect {

    private int turnsRemaining;

    public StunEffect() {
        this.turnsRemaining = 2;
    }

    @Override
    public void onTurnStart(Combatant combatant) {
        // Stun is checked externally via isStunned(); nothing to apply here.
    }

    @Override
    public void tick() {
        if (turnsRemaining > 0) {
            turnsRemaining--;
        }
    }

    @Override
    public boolean isExpired() {
        return turnsRemaining <= 0;
    }

    @Override
    public String getName() {
        return "Stun";
    }

    /** Returns how many turns of stun remain (for display). */
    public int getTurnsRemaining() {
        return turnsRemaining;
    }
}
