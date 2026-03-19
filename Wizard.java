package arena.combatant;

import arena.action.Action;
import arena.action.ArcaneBlastAction;

/**
 * Wizard player class.
 * HP: 200 | ATK: 50 | DEF: 10 | SPD: 20
 * Special: Arcane Blast — hits all enemies; each kill grants +10 ATK permanently.
 */
public class Wizard extends Player {

    public Wizard(String name) {
        super(name, 200, 50, 10, 20);
    }

    @Override
    public Action getSpecialSkill() {
        return new ArcaneBlastAction();
    }

    @Override
    public String getSpecialSkillName() {
        return "Arcane Blast";
    }
}
