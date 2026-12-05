public interface Gorget extends RPGAccessory {
    /** Get the current damage bonus provided by this gorget.
     * requires: none
     * returns: current damage bonus
     * effect: none
     */
    double getBonusDamage();

    /** Get the current defense bonus provided by this gorget.
     * requires: none
     * returns: current defense bonus
     * effect: none
     */
    double getBonusDefense();

    /** Increases this ring's level by 1 and scales up damage and defense bonuses.
     * requires: none
     * returns: current damage bonus
     * effects: increments level, increases damage and defense bonuses, and prints a level-up message
     */
    @Override
    void levelUP();
}
