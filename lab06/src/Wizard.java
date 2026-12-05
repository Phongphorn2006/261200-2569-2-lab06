public interface Wizard extends RPGCharacter {
    /** Casts a fireball spell to damage a target character.
     * requires: the target character to attack; must not be null
     * return: none
     * effects: reduces target a's HP (and may consume caster's mana)
     */
    void castFireballTo(Character a);

    /** Restores health points to this wizard.
     * requires: none
     * return: none
     * effects: increases current HP (and may consume mana)
     */
    void heal();
}
