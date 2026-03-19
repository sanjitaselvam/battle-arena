package arena.effect;

import arena.combatant.Combatant;

/**
 * When active, all incoming enemy attacks deal 0 damage.
 * Lasts for the current turn and the next turn (2 turns).
 * Checked externally by BattleEngine/TurnManager before applying damage.
 */
public class SmokeBombEffect implements StatusEffect {

    private int turnsRemaining;

    public SmokeBombEffect() {
        this.turnsRemaining = 2;
    }

    @Override
    public void onTurnStart(Combatant combatant) {
        // Nullification is handled externally; nothing to do here.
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
        return "Smoke Bomb";
    }

    public int getTurnsRemaining() {
        return turnsRemaining;
    }
}
