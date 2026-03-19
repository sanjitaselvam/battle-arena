package arena.level;

import arena.combatant.Combatant;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents one difficulty level's enemy configuration.
 * Holds the initial wave and an optional backup wave.
 * SRP: Pure data carrier for level configuration.
 */
public class Level {

    public enum Difficulty { EASY, MEDIUM, HARD }

    private final int levelNumber;
    private final Difficulty difficulty;
    private final List<Combatant> initialEnemies;
    private final List<Combatant> backupWave;
    private boolean backupSpawned;

    public Level(int levelNumber, Difficulty difficulty,
                 List<Combatant> initialEnemies, List<Combatant> backupWave) {
        this.levelNumber    = levelNumber;
        this.difficulty     = difficulty;
        this.initialEnemies = new ArrayList<>(initialEnemies);
        this.backupWave     = new ArrayList<>(backupWave);
        this.backupSpawned  = false;
    }

    public int getLevelNumber() { return levelNumber; }
    public Difficulty getDifficulty() { return difficulty; }
    public List<Combatant> getInitialEnemies() { return new ArrayList<>(initialEnemies); }
    public List<Combatant> getBackupWave() { return new ArrayList<>(backupWave); }
    public boolean hasBackupWave() { return !backupWave.isEmpty(); }
    public boolean isBackupSpawned() { return backupSpawned; }
    public void markBackupSpawned() { this.backupSpawned = true; }

    @Override
    public String toString() {
        return String.format("Level %d (%s)", levelNumber, difficulty);
    }
}
