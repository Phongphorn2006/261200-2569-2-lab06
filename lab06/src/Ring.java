public interface Ring extends RPGAccessory {
    /** Get the current mana bonus provided by this ring.
     * requires: none
     * returns: current mana bonus
     * effect: none
     */
    double getBonusMN();

    /** Get the current damage bonus provided by this ring.
     * requires: none
     * returns: current damage bonus
     * effect: none
     */
    double getBonusDamage();

    /** Increases this ring's level by 1 and scales up its mana and damage bonuses.
     * requires: none
     * returns: current damage bonus
     * effects: increments level, increases mana and damage bonuses, and prints a level-up message
     */
    @Override
    void levelUP();
}
