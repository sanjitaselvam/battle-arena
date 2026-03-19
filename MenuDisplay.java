package arena.ui;

/**
 * Boundary class: renders all non-battle menus and informational screens.
 * SRP: Only responsible for static screen output (no logic).
 */
public class MenuDisplay {

    private static final String BANNER =
            "╔══════════════════════════════════════════════════════╗\n" +
            "║        TURN-BASED COMBAT ARENA  (SC2002 AY25/26)     ║\n" +
            "╚══════════════════════════════════════════════════════╝";

    private static final String DIVIDER =
            "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━";

    public void printLoadingScreen() {
        System.out.println("\n" + BANNER);
        System.out.println();

        System.out.println(DIVIDER);
        System.out.println("  PLAYER CLASSES");
        System.out.println(DIVIDER);
        System.out.println("  Warrior   HP:260  ATK:40  DEF:20  SPD:30");
        System.out.println("    Special: Shield Bash — deal damage + stun target 2 turns");
        System.out.println();
        System.out.println("  Wizard    HP:200  ATK:50  DEF:10  SPD:20");
        System.out.println("    Special: Arcane Blast — hit all enemies; +10 ATK per kill");
        System.out.println();

        System.out.println(DIVIDER);
        System.out.println("  ENEMIES");
        System.out.println(DIVIDER);
        System.out.println("  Goblin    HP:55   ATK:35  DEF:15  SPD:25");
        System.out.println("  Wolf      HP:40   ATK:45  DEF:5   SPD:35");
        System.out.println();

        System.out.println(DIVIDER);
        System.out.println("  ITEMS");
        System.out.println(DIVIDER);
        System.out.println("  Potion      — Restore 100 HP (capped at max)");
        System.out.println("  Smoke Bomb  — Enemy attacks deal 0 damage for 2 turns");
        System.out.println("  Power Stone — Free use of special skill (no cooldown effect)");
        System.out.println();

        System.out.println(DIVIDER);
        System.out.println("  DIFFICULTY LEVELS");
        System.out.println(DIVIDER);
        System.out.println("  [1] Easy   — 3 Goblins");
        System.out.println("  [2] Medium — 1 Goblin + 1 Wolf  |  Backup: 2 Wolves");
        System.out.println("  [3] Hard   — 2 Goblins  |  Backup: 1 Goblin + 2 Wolves");
        System.out.println();
    }

    public void printChooseClass() {
        System.out.println(DIVIDER);
        System.out.println("  SELECT YOUR CLASS");
        System.out.println(DIVIDER);
    }

    public void printChooseItems() {
        System.out.println();
        System.out.println(DIVIDER);
        System.out.println("  SELECT YOUR ITEMS  (choose 2 — duplicates allowed)");
        System.out.println(DIVIDER);
    }

    public void printChooseDifficulty() {
        System.out.println();
        System.out.println(DIVIDER);
        System.out.println("  SELECT DIFFICULTY");
        System.out.println(DIVIDER);
    }

    public void printPostGameMenu() {
        System.out.println();
        System.out.println(DIVIDER);
        System.out.println("  WHAT WOULD YOU LIKE TO DO?");
        System.out.println(DIVIDER);
    }

    public void printGoodbye() {
        System.out.println("\n  Thanks for playing. Goodbye!\n");
    }
}
