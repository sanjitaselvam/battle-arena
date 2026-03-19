package arena.ui;

import arena.action.*;
import arena.combatant.Combatant;
import arena.combatant.Player;
import arena.engine.BattleContext;
import arena.item.Item;
import arena.item.PowerStone;

import java.util.List;
import java.util.Scanner;

/**
 * Boundary class: reads and validates player input from the CLI.
 * Translates raw user choices into Action objects for BattleEngine.
 * SRP: Only responsible for capturing and validating player decisions.
 */
public class InputHandler {

    private final Scanner scanner;

    public InputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    // ── Main action menu ─────────────────────────────────────────────────────

    /**
     * Presents the action menu and returns the chosen Action (fully configured).
     */
    public Action getPlayerAction(Player player, BattleContext ctx) {
        while (true) {
            System.out.println("\n  Choose your action:");
            System.out.println("  [1] Basic Attack");
            System.out.println("  [2] Defend");
            if (player.hasItems()) {
                System.out.println("  [3] Use Item");
            }
            if (player.isSpecialSkillReady()) {
                System.out.printf("  [4] %s (Special Skill)%n", player.getSpecialSkillName());
            } else {
                System.out.printf("  [4] %s (Cooldown: %d)%n",
                        player.getSpecialSkillName(), player.getSpecialSkillCooldown());
            }

            int choice = readInt("  > ", 1, 4);

            switch (choice) {
                case 1: {
                    Combatant target = pickEnemy(ctx);
                    return buildTargetedAction(new BasicAttackAction(), target);
                }
                case 2:
                    return new DefendAction();
                case 3: {
                    if (!player.hasItems()) {
                        System.out.println("  No items available.");
                        continue;
                    }
                    return getItemAction(player, ctx);
                }
                case 4: {
                    if (!player.isSpecialSkillReady()) {
                        System.out.printf("  Special skill on cooldown (%d turns remaining).%n",
                                player.getSpecialSkillCooldown());
                        continue;
                    }
                    // Arcane Blast is AOE — no target needed.
                    if (player.getSpecialSkillName().equals("Arcane Blast")) {
                        return new SpecialSkillAction();
                    }
                    Combatant target = pickEnemy(ctx);
                    return buildTargetedSpecialSkill(player, target);
                }
            }
        }
    }

    // ── Item sub-menu ────────────────────────────────────────────────────────

    private Action getItemAction(Player player, BattleContext ctx) {
        List<Item> items = player.getInventory();
        System.out.println("\n  Choose an item:");
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("  [%d] %s — %s%n", i + 1,
                    items.get(i).getName(), items.get(i).getDescription());
        }
        System.out.println("  [0] Back");

        int choice = readInt("  > ", 0, items.size());
        if (choice == 0) return getPlayerAction(player, ctx);

        Item chosen = items.get(choice - 1);

        // PowerStone needs a target for non-AOE skills.
        if (chosen instanceof PowerStone) {
            PowerStone ps = (PowerStone) chosen;
            if (!player.getSpecialSkillName().equals("Arcane Blast")) {
                Combatant target = pickEnemy(ctx);
                ps.setTarget(target);
            }
            return new ItemAction(ps);
        }

        return new ItemAction(chosen);
    }

    // ── Target selection ─────────────────────────────────────────────────────

    public Combatant pickEnemy(BattleContext ctx) {
        List<Combatant> living = ctx.getLivingEnemies();
        if (living.size() == 1) return living.get(0);

        System.out.println("\n  Choose a target:");
        for (int i = 0; i < living.size(); i++) {
            System.out.printf("  [%d] %s (HP: %d/%d)%n", i + 1,
                    living.get(i).getName(),
                    living.get(i).getHp(), living.get(i).getMaxHp());
        }
        int choice = readInt("  > ", 1, living.size());
        return living.get(choice - 1);
    }

    // ── Setup menus ──────────────────────────────────────────────────────────

    /** Returns 1 for Warrior, 2 for Wizard. */
    public int pickPlayerClass() {
        System.out.println("  [1] Warrior  (HP:260 ATK:40 DEF:20 SPD:30) — Shield Bash");
        System.out.println("  [2] Wizard   (HP:200 ATK:50 DEF:10 SPD:20) — Arcane Blast");
        return readInt("  > ", 1, 2);
    }

    /** Returns level number 1–3. */
    public int pickDifficulty() {
        System.out.println("  [1] Easy   — 3 Goblins");
        System.out.println("  [2] Medium — 1 Goblin + 1 Wolf  |  Backup: 2 Wolves");
        System.out.println("  [3] Hard   — 2 Goblins  |  Backup: 1 Goblin + 2 Wolves");
        return readInt("  > ", 1, 3);
    }

    /**
     * Presents the item shop. Player picks 2 items (duplicates allowed).
     * Returns an array of 2 chosen Item indices (1 = Potion, 2 = SmokeBomb, 3 = PowerStone).
     */
    public int[] pickItems() {
        System.out.println("  Pick 2 items (duplicates allowed):");
        System.out.println("  [1] Potion      — Restore 100 HP");
        System.out.println("  [2] Smoke Bomb  — Enemy attacks deal 0 damage for 2 turns");
        System.out.println("  [3] Power Stone — Free use of your special skill");
        int a = readInt("  First item > ", 1, 3);
        int b = readInt("  Second item > ", 1, 3);
        return new int[]{a, b};
    }

    /** Post-game menu. Returns 1=replay, 2=new game, 3=exit. */
    public int pickPostGame() {
        System.out.println("  [1] Play again with same settings");
        System.out.println("  [2] New game (return to home screen)");
        System.out.println("  [3] Exit");
        return readInt("  > ", 1, 3);
    }

    // ── Primitive input helpers ───────────────────────────────────────────────

    private Action buildTargetedAction(final Action inner, final Combatant target) {
        return new Action() {
            @Override
            public String execute(Combatant actor, Combatant ignored,
                                  arena.engine.BattleContext ctx) {
                return inner.execute(actor, target, ctx);
            }
            @Override
            public String getName() { return inner.getName(); }
        };
    }

    private Action buildTargetedSpecialSkill(Player player, Combatant target) {
        return new Action() {
            @Override
            public String execute(Combatant actor, Combatant ignored,
                                  arena.engine.BattleContext ctx) {
                String log = player.getSpecialSkill().execute(actor, target, ctx);
                player.triggerSpecialSkillCooldown();
                return log + " [Cooldown set to 3]";
            }
            @Override
            public String getName() { return player.getSpecialSkillName(); }
        };
    }

    public int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = scanner.nextLine().trim();
                int val = Integer.parseInt(line);
                if (val >= min && val <= max) return val;
                System.out.printf("  Please enter a number between %d and %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input — please enter a number.");
            }
        }
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
