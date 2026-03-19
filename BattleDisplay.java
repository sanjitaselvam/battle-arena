package arena.ui;

import arena.combatant.Combatant;
import arena.combatant.Player;
import arena.effect.StatusEffect;
import arena.engine.BattleContext;

import java.util.List;

/**
 * Boundary class: renders all battle-related output to the console.
 * SRP: Only responsible for display — no game logic lives here.
 */
public class BattleDisplay {

    private static final String DIVIDER =
            "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━";
    private static final String THIN =
            "──────────────────────────────────────────────────────";

    public void printBattleStart(BattleContext ctx) {
        System.out.println("\n" + DIVIDER);
        System.out.println("  BATTLE START");
        System.out.println(DIVIDER);
        printStatus(ctx);
    }

    public void printRoundHeader(int round) {
        System.out.println("\n" + DIVIDER);
        System.out.printf("  ROUND %d%n", round);
        System.out.println(DIVIDER);
    }

    public void printActionLog(String log) {
        if (log == null || log.isBlank()) return;
        for (String line : log.split("\n")) {
            System.out.println("  " + line);
        }
    }

    public void printStunSkip(Combatant c) {
        System.out.printf("  %s is STUNNED — turn skipped!%n", c.getName());
    }

    public void printBackupSpawn(List<Combatant> spawned) {
        System.out.println("\n  *** BACKUP SPAWN! New enemies arrive: ***");
        for (Combatant c : spawned) {
            System.out.printf("  + %s (HP:%d ATK:%d DEF:%d SPD:%d)%n",
                    c.getName(), c.getHp(), c.getAttack(),
                    c.getDefense(), c.getSpeed());
        }
        System.out.println();
    }

    public void printRoundSummary(BattleContext ctx) {
        System.out.println("\n  " + THIN);
        System.out.printf("  End of Round %d%n", ctx.getRoundNumber());
        printStatus(ctx);
    }

    private void printStatus(BattleContext ctx) {
        Player p = ctx.getPlayer();
        System.out.printf("%n  Player: %s  HP:%d/%d  DEF:%d  CD:%d%n",
                p.getName(), p.getHp(), p.getMaxHp(),
                p.getDefense(), p.getSpecialSkillCooldown());

        // Print active effects on player
        for (StatusEffect e : p.getActiveEffects()) {
            System.out.printf("    [%s active]%n", e.getName());
        }

        // Items
        if (!p.getInventory().isEmpty()) {
            StringBuilder items = new StringBuilder("  Items: ");
            p.getInventory().forEach(i -> items.append(i.getName()).append("  "));
            System.out.println(items);
        } else {
            System.out.println("  Items: (none)");
        }

        // Enemies
        System.out.println("  Enemies:");
        for (Combatant e : ctx.getEnemies()) {
            if (e.isAlive()) {
                String effects = "";
                if (e.isStunned()) effects += " [STUNNED]";
                System.out.printf("    %s  HP:%d/%d%s%n",
                        e.getName(), e.getHp(), e.getMaxHp(), effects);
            } else {
                System.out.printf("    %s  [ELIMINATED]%n", e.getName());
            }
        }
    }

    public void printVictory(BattleContext ctx) {
        Player p = ctx.getPlayer();
        System.out.println("\n" + DIVIDER);
        System.out.println("  *** VICTORY! Congratulations — all enemies defeated! ***");
        System.out.println(DIVIDER);
        System.out.printf("  Remaining HP : %d / %d%n", p.getHp(), p.getMaxHp());
        System.out.printf("  Total Rounds : %d%n", ctx.getRoundNumber());
        if (!p.getInventory().isEmpty()) {
            StringBuilder items = new StringBuilder("  Items Left   : ");
            p.getInventory().forEach(i -> items.append(i.getName()).append("  "));
            System.out.println(items);
        }
        System.out.println(DIVIDER);
    }

    public void printDefeat(BattleContext ctx) {
        long remaining = ctx.getLivingEnemies().size();
        System.out.println("\n" + DIVIDER);
        System.out.println("  *** DEFEATED. Don't give up — try again! ***");
        System.out.println(DIVIDER);
        System.out.printf("  Enemies Remaining : %d%n", remaining);
        System.out.printf("  Total Rounds      : %d%n", ctx.getRoundNumber());
        System.out.println(DIVIDER);
    }
}
