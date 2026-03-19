package arena.engine;

import arena.combatant.Combatant;
import arena.combatant.Player;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds the mutable state of an ongoing battle round.
 * Passed to Actions and Items so they can read/modify battle state
 * without coupling to BattleEngine directly.
 * SRP: Data carrier only — no logic lives here.
 */
public class BattleContext {

    private final Player player;
    private final List<Combatant> enemies;
    private int roundNumber;
    private String lastActionLog;

    public BattleContext(Player player, List<Combatant> enemies) {
        this.player = player;
        this.enemies = new ArrayList<>(enemies);
        this.roundNumber = 1;
        this.lastActionLog = "";
    }

    // ── Accessors ────────────────────────────────────────────────────────────

    public Player getPlayer() { return player; }

    public List<Combatant> getEnemies() { return enemies; }

    /** Returns only living enemies. */
    public List<Combatant> getLivingEnemies() {
        List<Combatant> living = new ArrayList<>();
        for (Combatant e : enemies) {
            if (e.isAlive()) living.add(e);
        }
        return living;
    }

    public int getRoundNumber() { return roundNumber; }
    public void incrementRound() { roundNumber++; }

    /** Adds a newly spawned enemy to the active enemy list. */
    public void addEnemy(Combatant enemy) {
        enemies.add(enemy);
    }

    public String getLastActionLog() { return lastActionLog; }
    public void setLastActionLog(String log) { this.lastActionLog = log; }

    /** Checks if all enemies (initial + backup) are defeated. */
    public boolean allEnemiesDefeated() {
        for (Combatant e : enemies) {
            if (e.isAlive()) return false;
        }
        return true;
    }
}
