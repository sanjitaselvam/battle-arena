package arena.combatant;

import arena.effect.StatusEffect;
import arena.effect.StunEffect;
import arena.effect.DefenseBoostEffect;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for all battle participants.
 * LSP: Player and Enemy are interchangeable as Combatant.
 * SRP: Holds only combat stats and effect management.
 */
public abstract class Combatant {

    private final String name;
    private int hp;
    private final int maxHp;
    private int attack;
    private int defense;
    private final int speed;
    private boolean alive;
    private final List<StatusEffect> activeEffects;

    protected Combatant(String name, int hp, int attack, int defense, int speed) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.alive = true;
        this.activeEffects = new ArrayList<>();
    }

    // ── Combat helpers ──────────────────────────────────────────────────────

    /**
     * Applies damage after accounting for defense.
     * Damage = max(0, incomingAttack - defense). HP cannot go below 0.
     * Returns actual damage dealt.
     */
    public int receiveDamage(int incomingAttack) {
        int damage = Math.max(0, incomingAttack - this.defense);
        this.hp = Math.max(0, this.hp - damage);
        if (this.hp == 0) {
            this.alive = false;
        }
        return damage;
    }

    /**
     * Heals the combatant. HP cannot exceed maxHp.
     * Returns actual HP restored.
     */
    public int heal(int amount) {
        int before = this.hp;
        this.hp = Math.min(this.maxHp, this.hp + amount);
        return this.hp - before;
    }

    // ── Status effect management ─────────────────────────────────────────────

    public void addEffect(StatusEffect effect) {
        activeEffects.add(effect);
    }

    /**
     * Ticks all active effects at end of this combatant's turn
     * and removes any that have expired.
     */
    public void tickEffects() {
        List<StatusEffect> toRemove = new ArrayList<>();
        for (StatusEffect e : activeEffects) {
            e.tick();
            if (e.isExpired()) {
                // If it was a DefenseBoostEffect, remove the bonus first.
                if (e instanceof DefenseBoostEffect) {
                    ((DefenseBoostEffect) e).removeBonus(this);
                }
                toRemove.add(e);
            }
        }
        activeEffects.removeAll(toRemove);
    }

    /** Returns true if this combatant is currently stunned. */
    public boolean isStunned() {
        for (StatusEffect e : activeEffects) {
            if (e instanceof StunEffect && !e.isExpired()) {
                return true;
            }
        }
        return false;
    }

    /** Returns true if the smoke bomb effect is protecting this combatant. */
    public boolean hasSmokeBombActive() {
        for (StatusEffect e : activeEffects) {
            if (e instanceof arena.effect.SmokeBombEffect && !e.isExpired()) {
                return true;
            }
        }
        return false;
    }

    /** Returns a copy of active effects for display. */
    public List<StatusEffect> getActiveEffects() {
        return new ArrayList<>(activeEffects);
    }

    // ── Getters & setters ────────────────────────────────────────────────────

    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }
    public int getSpeed() { return speed; }
    public boolean isAlive() { return alive; }

    public void setAttack(int attack) { this.attack = attack; }
    public void setDefense(int defense) { this.defense = defense; }

    @Override
    public String toString() {
        return String.format("%s [HP: %d/%d | ATK: %d | DEF: %d | SPD: %d]",
                name, hp, maxHp, attack, defense, speed);
    }
}
