package arena.action;

import arena.combatant.Combatant;
import arena.effect.DefenseBoostEffect;
import arena.engine.BattleContext;

/**
 * Increases the actor's defense by 10 for the current round and the next round.
 * SRP: Only responsible for applying the defense boost effect.
 */
public class DefendAction implements Action {

    @Override
    public String execute(Combatant actor, Combatant target, BattleContext ctx) {
        DefenseBoostEffect boost = new DefenseBoostEffect();
        boost.applyBonus(actor);
        actor.addEffect(boost);
        return String.format("%s defends! DEF +10 for 2 rounds (DEF now: %d)",
                actor.getName(), actor.getDefense());
    }

    @Override
    public String getName() {
        return "Defend";
    }
}
