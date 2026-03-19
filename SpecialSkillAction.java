package arena.action;

import arena.combatant.Combatant;
import arena.combatant.Player;
import arena.engine.BattleContext;

/**
 * Triggers the player's class-specific special skill and sets the 3-turn cooldown.
 * Delegates actual skill logic to the Player's getSpecialSkill() action.
 * SRP: Only responsible for cooldown management and delegation.
 */
public class SpecialSkillAction implements Action {

    @Override
    public String execute(Combatant actor, Combatant target, BattleContext ctx) {
        if (!(actor instanceof Player)) {
            return actor.getName() + " cannot use a special skill.";
        }
        Player player = (Player) actor;
        Action skill = player.getSpecialSkill();
        String log = skill.execute(actor, target, ctx);
        player.triggerSpecialSkillCooldown();
        return log + " [Cooldown set to 3]";
    }

    @Override
    public String getName() {
        return "Special Skill";
    }
}
