package arena.item;

import arena.combatant.Combatant;
import arena.combatant.Player;
import arena.engine.BattleContext;

/**
 * Single-use item: triggers the player's special skill effect once for free.
 * Does NOT start or change the cooldown timer in any way.
 * SRP: Only responsible for free skill invocation.
 */
public class PowerStone implements Item {

    /** The target to pass to the special skill — set before use via setTarget(). */
    private Combatant target;

    public void setTarget(Combatant target) {
        this.target = target;
    }

    @Override
    public void use(Combatant user, BattleContext ctx) {
        if (!(user instanceof Player)) {
            ctx.setLastActionLog("Only players can use the Power Stone.");
            return;
        }
        Player player = (Player) user;
        // Execute the raw skill action directly — bypass SpecialSkillAction to avoid cooldown.
        String log = player.getSpecialSkill().execute(user, target, ctx);
        ctx.setLastActionLog(String.format(
                "%s uses Power Stone → %s triggered for free! (Cooldown unchanged)\n%s",
                user.getName(), player.getSpecialSkillName(), log));
    }

    @Override
    public String getName() {
        return "Power Stone";
    }

    @Override
    public String getDescription() {
        return "Free use of your special skill (no cooldown effect)";
    }
}
