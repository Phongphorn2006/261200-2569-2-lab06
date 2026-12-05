public interface RPGAccessory {
    /** Get the name of this accessory.
     * requires: none
     * returns: this accessory's name
     * effect: none
     */
    String getName();

    /** Get the current level of this accessory.
     * requires: none
     * returns: this accessory's level
     * effect: none
     */
    int getLevel();

    /** Increases this accessory's level by 1.
     * requires: none
     * return: none
     * effects: increments level by 1
     */
    void levelUP();
}

