package arena.effect;

import arena.combatant.Combatant;

/**
 * Represents a persistent effect applied to a combatant across turns.
 * OCP: New effects can be added without modifying BattleEngine.
 * ISP: Only methods all effects need are declared here.
 */
public interface StatusEffect {

    /** Called at the start of the affected combatant's turn. */
    void onTurnStart(Combatant combatant);

    /** Called at the end of the affected combatant's turn to tick down duration. */
    void tick();

    /** Returns true when this effect has run its course and should be removed. */
    boolean isExpired();

    /** Human-readable name for display purposes. */
    String getName();
}
