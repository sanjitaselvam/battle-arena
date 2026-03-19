package arena.combatant;

import arena.action.Action;
import arena.action.ShieldBashAction;

/**
 * Warrior player class.
 * HP: 260 | ATK: 40 | DEF: 20 | SPD: 30
 * Special: Shield Bash — attacks target and stuns for 2 turns.
 */
public class Warrior extends Player {

    public Warrior(String name) {
        super(name, 260, 40, 20, 30);
    }

    @Override
    public Action getSpecialSkill() {
        return new ShieldBashAction();
    }

    @Override
    public String getSpecialSkillName() {
        return "Shield Bash";
    }
}
