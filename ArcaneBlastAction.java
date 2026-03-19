package arena.action;

import arena.combatant.Combatant;
import arena.engine.BattleContext;

import java.util.List;

/**
 * Wizard special skill: deals BasicAttack damage to ALL living enemies.
 * Each enemy killed by this blast permanently adds +10 to the Wizard's ATK
 * for the rest of the level.
 * SRP: Only responsible for Arcane Blast AOE logic and ATK buff application.
 */
public class ArcaneBlastAction implements Action {

    @Override
    public String execute(Combatant actor, Combatant target, BattleContext ctx) {
        List<Combatant> targets = ctx.getLivingEnemies();
        if (targets.isEmpty()) {
            return actor.getName() + " unleashes Arcane Blast — but there are no targets!";
        }

        StringBuilder log = new StringBuilder();
        log.append(actor.getName()).append(" unleashes Arcane Blast on all enemies!\n");

        int kills = 0;
        for (Combatant enemy : targets) {
            int damage = enemy.receiveDamage(actor.getAttack());
            log.append(String.format("  → %s: %d damage (HP: %d/%d)",
                    enemy.getName(), damage, enemy.getHp(), enemy.getMaxHp()));
            if (!enemy.isAlive()) {
                log.append(" ✗ ELIMINATED");
                kills++;
            }
            log.append("\n");
        }

        if (kills > 0) {
            int bonus = kills * 10;
            actor.setAttack(actor.getAttack() + bonus);
            log.append(String.format("  Arcane Blast killed %d enemy(s)! ATK +%d → ATK now: %d",
                    kills, bonus, actor.getAttack()));
        }

        return log.toString().trim();
    }

    @Override
    public String getName() {
        return "Arcane Blast";
    }
}
