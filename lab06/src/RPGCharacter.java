public interface RPGCharacter {
    /** Get the field of character for getName() / getLevel() / getCurrentHP() /
     *  getCurrentMN() / getDamage() / getDefense() / getRunSpeed() / getMaxRunSpeed()
     * requires: none
     * return: exact current value of the respective field
     *         (name, level, hp, mn, totalDamage, totalDefense, currentRunSpeed).
     * effect: none
     * */
    String getName();
    int getLevel();
    double getCurrentHP();
    double getCurrentMN();
    double getDamage();
    double getDefense();
    double getRunSpeed();
    double getMaxRunSpeed();

    /** Increments level by 1 and update your hp, mn ,and recalculate stats
     * requires: none
     * return: The character's level increases by 1, stats are updated,
     *         mn increases by 2 * new level, and hp increases by 10 * new level
     * effect: none
     * */
    void levelUP();

    /** Get the current damage
     * requires: none
     * return: the current damage
     * effect: none
     * */
    double attack();

    /** Reduces the character's HP when taking incoming damage.
     * requires: damage >= 0  that want to reduce hp
     * return: none
     * effect: modifies hp; prints a death message to the console if hp reaches 0.
     * */
    void getAttacked(double damage);

    /** Equips a sword or shield to the character.(overloading method)
     * requires: The weapon argument is a valid object,It can be null.
     * return: The character holds the given weapon in the respective slot,
     *         and total stats reflect the new equipment.
     * effect: Updates the sword or shield reference and recalculates stats.
     * */
    void equipWeapon(Sword sword);
    void equipWeapon(Shield shield);

    /** Unequips a sword or shield from the character.(overloading method)
     * requires: The weapon argument is a valid object,It can be null.
     * return: If a weapon was in that slot, the slot becomes null
     *         and stats are updated; otherwise, state remains unchanged.
     * effect: Updates the sword or shield reference and recalculates stats.
     * */
    void unequipWeapon(Sword sword);
    void unequipWeapon(Shield shield);

    /** Equips an accessory if the character has an available slot.
     * requires: acc is not null.
     * return: If the accessory list had fewer than 3 items, acc is added,
     *         total stats are updated, and if acc is a Ring,
     *         mn increases by the ring's bonus; otherwise, the state is unchanged.
     * effect: Modifies accessories, mn, and total stats;
     *         prints a confirmation or "not found" message to the console.
     * */
    void equipAccessory(Accessory acc);

    /**Unequips a specific equipped accessory from the character.
     * requires: acc is not null.
     * return: If acc was equipped, it is removed from the list,
     *         total stats are updated, and if acc is a Ring,
     *         mn decreases by the ring's bonus; otherwise, state is unchanged.
     * effect: Modifies accessories, mn, and total stats;
     *         prints a confirmation or "not found" message to the console.
     * */
    void unequipAccessory(Accessory acc);

    /**Displays the character's current stats and character's equipment.
     * requires: none
     * return: Character stats are up-to-date and all status details are output
     * effect: Recalculates stats
     * */
    void charStatus();

}

