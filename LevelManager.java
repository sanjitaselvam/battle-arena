package arena.level;

import arena.combatant.Combatant;
import arena.combatant.Goblin;
import arena.combatant.Wolf;
import arena.engine.BattleContext;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Builds the three game levels and handles backup spawn logic.
 * SRP: Only responsible for level construction and spawn management.
 * OCP: New levels can be added by creating more Level objects here.
 */
public class LevelManager {

    /**
     * Returns a freshly constructed Level for the given level number (1–3).
     * Each call creates new enemy instances so state is clean.
     */
    public static Level buildLevel(int levelNumber) {
        switch (levelNumber) {
            case 1:
                return new Level(1, Level.Difficulty.EASY,
                        Arrays.asList(
                                new Goblin("Goblin A"),
                                new Goblin("Goblin B"),
                                new Goblin("Goblin C")),
                        Collections.emptyList());
            case 2:
                return new Level(2, Level.Difficulty.MEDIUM,
                        Arrays.asList(
                                new Goblin("Goblin"),
                                new Wolf("Wolf")),
                        Arrays.asList(
                                new Wolf("Wolf A"),
                                new Wolf("Wolf B")));
            case 3:
                return new Level(3, Level.Difficulty.HARD,
                        Arrays.asList(
                                new Goblin("Goblin A"),
                                new Goblin("Goblin B")),
                        Arrays.asList(
                                new Goblin("Goblin C"),
                                new Wolf("Wolf A"),
                                new Wolf("Wolf B")));
            default:
                throw new IllegalArgumentException("No level defined for number: " + levelNumber);
        }
    }

    /**
     * Checks whether the initial wave is fully defeated and a backup wave
     * is available but not yet spawned. If so, spawns it into the context.
     * Returns the backup wave list if spawned, empty list otherwise.
     */
    public static List<Combatant> checkAndTriggerBackup(Level level, BattleContext ctx) {
        if (level.isBackupSpawned() || !level.hasBackupWave()) {
            return Collections.emptyList();
        }
        // Check if ALL current enemies in context are defeated.
        if (!ctx.allEnemiesDefeated()) {
            return Collections.emptyList();
        }
        // Spawn backup wave.
        List<Combatant> backup = level.getBackupWave();
        for (Combatant c : backup) {
            ctx.addEnemy(c);
        }
        level.markBackupSpawned();
        return backup;
    }

    public static String getDifficultyDescription(int levelNumber) {
        switch (levelNumber) {
            case 1: return "Easy   — 3 Goblins";
            case 2: return "Medium — 1 Goblin + 1 Wolf  |  Backup: 2 Wolves";
            case 3: return "Hard   — 2 Goblins  |  Backup: 1 Goblin + 2 Wolves";
            default: return "Unknown level";
        }
    }
}
