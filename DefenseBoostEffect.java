package arena.effect;

import arena.combatant.Combatant;

/**
 * Temporarily increases a combatant's defense by 10 for 2 turns
 * (current round + next round), applied by the Defend action.
 */
public class DefenseBoostEffect implements StatusEffect {

    private static final int DEFENSE_BONUS = 10;
    private int turnsRemaining;
    private boolean bonusApplied = false;

    public DefenseBoostEffect() {
        this.turnsRemaining = 2;
    }

    @Override
    public void onTurnStart(Combatant combatant) {
        // Bonus is applied once on creation (in Defend action) and removed on expiry.
    }

    /** Apply the defense bonus to the combatant. Called once when effect is created. */
    public void applyBonus(Combatant combatant) {
        if (!bonusApplied) {
            combatant.setDefense(combatant.getDefense() + DEFENSE_BONUS);
            bonusApplied = true;
        }
    }

    /** Remove the defense bonus from the combatant. Called when effect expires. */
    public void removeBonus(Combatant combatant) {
        if (bonusApplied) {
            combatant.setDefense(combatant.getDefense() - DEFENSE_BONUS);
            bonusApplied = false;
        }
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
        return "Defense Boost";
    }

    public int getDefenseBonus() {
        return DEFENSE_BONUS;
    }
}
