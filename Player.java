package arena.combatant;

import arena.item.Item;
import arena.action.Action;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base for all player-controlled combatants.
 * Adds inventory management and special skill cooldown tracking.
 */
public abstract class Player extends Combatant {

    private final List<Item> inventory;
    private int specialSkillCooldown; // 0 = ready, >0 = turns remaining

    protected Player(String name, int hp, int attack, int defense, int speed) {
        super(name, hp, attack, defense, speed);
        this.inventory = new ArrayList<>();
        this.specialSkillCooldown = 0;
    }

    // ── Special skill ────────────────────────────────────────────────────────

    /** Returns the class-specific special skill Action. */
    public abstract Action getSpecialSkill();

    /** Returns the display name of this player's special skill. */
    public abstract String getSpecialSkillName();

    public boolean isSpecialSkillReady() {
        return specialSkillCooldown == 0;
    }

    /**
     * Sets cooldown to 3 after using the special skill.
     * Called by SpecialSkillAction (not by PowerStone).
     */
    public void triggerSpecialSkillCooldown() {
        this.specialSkillCooldown = 3;
    }

    /**
     * Decrements cooldown by 1 at the end of this player's turn.
     * Only called when the player actually takes a turn.
     */
    public void decrementCooldown() {
        if (specialSkillCooldown > 0) {
            specialSkillCooldown--;
        }
    }

    public int getSpecialSkillCooldown() {
        return specialSkillCooldown;
    }

    // ── Inventory ────────────────────────────────────────────────────────────

    public void addItem(Item item) {
        inventory.add(item);
    }

    public List<Item> getInventory() {
        return new ArrayList<>(inventory);
    }

    public boolean hasItems() {
        return !inventory.isEmpty();
    }

    /** Removes an item from inventory after use. */
    public void removeItem(Item item) {
        inventory.remove(item);
    }
}
