package arena.engine;

import arena.action.Action;
import arena.action.BasicAttackAction;
import arena.combatant.Combatant;
import arena.combatant.Enemy;
import arena.combatant.Player;
import arena.effect.StatusEffect;
import arena.effect.StunEffect;
import arena.level.Level;
import arena.level.LevelManager;
import arena.strategy.TurnOrderStrategy;
import arena.ui.BattleDisplay;
import arena.ui.InputHandler;

import java.util.List;

/**
 * Orchestrates the battle loop: round management, turn ordering, action
 * processing, and win/loss detection.
 *
 * DIP: Depends on TurnOrderStrategy, Action, Combatant — never concrete types.
 * SRP: Only responsible for battle flow; display and input are delegated to UI.
 * OCP: New actions or effects integrate without modifying this class.
 */
public class BattleEngine {

    private final TurnOrderStrategy turnOrderStrategy;
    private final BattleDisplay display;
    private final InputHandler input;

    public BattleEngine(TurnOrderStrategy turnOrderStrategy,
                        BattleDisplay display,
                        InputHandler input) {
        this.turnOrderStrategy = turnOrderStrategy;
        this.display           = display;
        this.input             = input;
    }

    /**
     * Runs the full battle for one level.
     * @return true if the player won, false if defeated.
     */
    public boolean runBattle(BattleContext ctx, Level level) {
        display.printBattleStart(ctx);

        while (true) {
            display.printRoundHeader(ctx.getRoundNumber());

            // ── Backup spawn check (before turn order for this round) ──────
            List<Combatant> spawned = LevelManager.checkAndTriggerBackup(level, ctx);
            if (!spawned.isEmpty()) {
                display.printBackupSpawn(spawned);
            }

            // ── Build turn order for this round ───────────────────────────
            List<Combatant> turnOrder = turnOrderStrategy.getTurnOrder(
                    ctx.getEnemies().size() > 0
                            ? mergeForOrder(ctx)
                            : List.of(ctx.getPlayer()));

            // ── Process each combatant's turn ─────────────────────────────
            for (Combatant current : turnOrder) {
                if (!current.isAlive()) continue;

                // Apply turn-start effects (ticks happen after action).
                applyTurnStartEffects(current);

                // Check stun.
                if (current.isStunned()) {
                    display.printStunSkip(current);
                    current.tickEffects();
                    continue;
                }

                // Dispatch turn.
                if (current instanceof Player) {
                    handlePlayerTurn((Player) current, ctx);
                } else if (current instanceof Enemy) {
                    handleEnemyTurn((Enemy) current, ctx);
                }

                current.tickEffects();

                // Check win/loss after every individual action.
                if (!ctx.getPlayer().isAlive()) {
                    display.printDefeat(ctx);
                    return false;
                }
                if (ctx.allEnemiesDefeated() && !level.hasBackupWave()) {
                    display.printVictory(ctx);
                    return true;
                }
                if (ctx.allEnemiesDefeated() && level.isBackupSpawned()) {
                    display.printVictory(ctx);
                    return true;
                }
            }

            display.printRoundSummary(ctx);
            ctx.incrementRound();
        }
    }

    // ── Player turn ──────────────────────────────────────────────────────────

    private void handlePlayerTurn(Player player, BattleContext ctx) {
        Action action = input.getPlayerAction(player, ctx);
        // For actions that need a target (BasicAttack, ShieldBash, PowerStone),
        // the InputHandler resolves the target and wraps it in the action.
        // ItemAction and DefendAction pass null as target.
        String log = action.execute(player, null, ctx);
        display.printActionLog(log);
        if (!ctx.getLastActionLog().isEmpty()) {
            display.printActionLog(ctx.getLastActionLog());
            ctx.setLastActionLog("");
        }
        player.decrementCooldown();
    }

    // ── Enemy turn ───────────────────────────────────────────────────────────

    private void handleEnemyTurn(Enemy enemy, BattleContext ctx) {
        Player player = ctx.getPlayer();
        Action action = enemy.chooseAction(ctx);

        // If smoke bomb is active, zeroise damage before applying.
        if (player.hasSmokeBombActive()) {
            display.printActionLog(String.format(
                    "%s attacks %s — blocked by Smoke Bomb! (0 damage)",
                    enemy.getName(), player.getName()));
        } else {
            String log = action.execute(enemy, player, ctx);
            display.printActionLog(log);
        }
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private void applyTurnStartEffects(Combatant combatant) {
        for (StatusEffect e : combatant.getActiveEffects()) {
            e.onTurnStart(combatant);
        }
    }

    /** Merges player and living enemies into one list for turn-order sorting. */
    private List<Combatant> mergeForOrder(BattleContext ctx) {
        java.util.List<Combatant> all = new java.util.ArrayList<>();
        all.add(ctx.getPlayer());
        all.addAll(ctx.getLivingEnemies());
        return all;
    }
}
