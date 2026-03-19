package arena.item;

import arena.combatant.Combatant;
import arena.engine.BattleContext;

/**
 * Represents a usable, single-use item.
 * OCP: New item types added without modifying BattleEngine.
 * ISP: Only use() is required of all items.
 */
public interface Item {

    /**
     * Applies this item's effect.
     *
     * @param user the combatant using the item
     * @param ctx  the current battle context
     */
    void use(Combatant user, BattleContext ctx);

    /** Display name for menus and logs. */
    String getName();

    /** Short description shown in the item selection menu. */
    String getDescription();
}
