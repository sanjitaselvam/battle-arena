package arena.ui;

import arena.combatant.Player;
import arena.combatant.Warrior;
import arena.combatant.Wizard;
import arena.engine.BattleContext;
import arena.engine.BattleEngine;
import arena.item.Item;
import arena.item.Potion;
import arena.item.PowerStone;
import arena.item.SmokeBomb;
import arena.level.Level;
import arena.level.LevelManager;
import arena.strategy.SpeedBasedTurnOrder;

import java.util.Scanner;

/**
 * Application entry point. Wires together all components and drives the
 * game loop (new game → battle → post-game menu → repeat or exit).
 * SRP: Only responsible for top-level orchestration.
 */
public class GameCLI {

    public static void main(String[] args) {
        Scanner scanner    = new Scanner(System.in);
        InputHandler input  = new InputHandler(scanner);
        MenuDisplay  menu   = new MenuDisplay();
        BattleDisplay battle = new BattleDisplay();

        menu.printLoadingScreen();

        boolean running = true;
        // Store last settings for "replay with same settings" option.
        int lastClassChoice = -1;
        int[] lastItemChoices = null;
        int lastLevelChoice = -1;

        while (running) {
            // ── Character selection ───────────────────────────────────────
            menu.printChooseClass();
            int classChoice = (lastClassChoice > 0)
                    ? lastClassChoice
                    : input.pickPlayerClass();
            lastClassChoice = classChoice;

            Player player = classChoice == 1
                    ? new Warrior("Warrior")
                    : new Wizard("Wizard");

            // ── Item selection ────────────────────────────────────────────
            menu.printChooseItems();
            int[] itemChoices = (lastItemChoices != null)
                    ? lastItemChoices
                    : input.pickItems();
            lastItemChoices = itemChoices;

            for (int choice : itemChoices) {
                player.addItem(buildItem(choice));
            }

            // ── Difficulty selection ──────────────────────────────────────
            menu.printChooseDifficulty();
            int levelChoice = (lastLevelChoice > 0)
                    ? lastLevelChoice
                    : input.pickDifficulty();
            lastLevelChoice = levelChoice;

            // ── Build level and context ───────────────────────────────────
            Level level = LevelManager.buildLevel(levelChoice);
            BattleContext ctx = new BattleContext(player, level.getInitialEnemies());

            // ── Run the battle ────────────────────────────────────────────
            BattleEngine engine = new BattleEngine(
                    new SpeedBasedTurnOrder(), battle, input);
            engine.runBattle(ctx, level);

            // ── Post-game menu ────────────────────────────────────────────
            menu.printPostGameMenu();
            int postChoice = input.pickPostGame();

            switch (postChoice) {
                case 1:
                    // Replay with same settings — loop back with saved choices.
                    break;
                case 2:
                    // New game — clear saved settings and show loading screen again.
                    lastClassChoice  = -1;
                    lastItemChoices  = null;
                    lastLevelChoice  = -1;
                    menu.printLoadingScreen();
                    break;
                case 3:
                    running = false;
                    menu.printGoodbye();
                    break;
            }
        }

        scanner.close();
    }

    /** Maps item menu choice (1–3) to a fresh Item instance. */
    private static Item buildItem(int choice) {
        switch (choice) {
            case 1: return new Potion();
            case 2: return new SmokeBomb();
            case 3: return new PowerStone();
            default: throw new IllegalArgumentException("Unknown item choice: " + choice);
        }
    }
}
