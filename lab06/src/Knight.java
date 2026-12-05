public interface Knight extends RPGCharacter {
    /**Performs a heavy slash attack on a target character using mana.
     * requires: the target character to attack; must not be null
     * return: none
     * effect: if this Crusader has enough mana, reduces mana and deals 1.5x attack damage to target,
     *         otherwise prints a low-mana warning.
     * */
    void slashTo(Character a);

    /** Defensive stance to halve the next incoming attack.
     * requires: none
     * return: none
     * effects: halves incoming damage for the next getAttacked call and prints a guard message
     */
    void guard();
}
