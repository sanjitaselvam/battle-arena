package arena.action;

import arena.combatant.Combatant;
import arena.combatant.Player;
import arena.engine.BattleContext;
import arena.item.Item;

/**
 * Wraps an Item and delegates execution to it.
 * Removes the item from the player's inventory after use.
 * SRP: Only responsible for bridging Action → Item and removing the consumed item.
 */
public class ItemAction implements Action {

    private final Item item;

    public ItemAction(Item item) {
        this.item = item;
    }

    @Override
    public String execute(Combatant actor, Combatant target, BattleContext ctx) {
        item.use(actor, ctx);
        if (actor instanceof Player) {
            ((Player) actor).removeItem(item);
        }
        return String.format("%s uses %s!", actor.getName(), item.getName());
    }

    @Override
    public String getName() {
        return "Use " + item.getName();
    }
}
