# AI Usage Log (Lab 06: Specifications & Code Review)

## 1. Method Specification Generation & Clarification
* **Prompt / Action:** Provided source code from the previous lab (`Character.java`, `Crusader.java`, `Accessory.java`, `EldenRing.java`, `SteelGorget.java`, `Wizard.java`) and asked for basic English declarative specifications (description, preconditions, postconditions, and side effects) for each implemented method.
* **AI Output:** Generated declarative specifications for all classes, explaining what each method guarantees to be true rather than step-by-step operational details.
* **Follow-up & Refinement:** 
  * Asked for the difference between `effects` and `postconditions`.
  * Uploaded Lecture 06 slides (`Designing Specifications`) to align the format with course guidelines—specifically following the **Do's and Don'ts** (describing only observable behavior for clients, omitting private fields, local variables, and internal source code details) and using the exact keywords (`requires:`, `returns:`, `effects:`).
  * Verified and refined the specifications across all classes and interfaces.

## 2. Code Review & Report Creation
* **Prompt / Action:** Uploaded the remaining project files (`Knight.java`, `Main.java`, `Ring.java`, `RPGAccessory.java`, `RPGCharacter.java`, `Shield.java`, `Spellcaster.java`, `Sword.java`) and requested a Code Review report in Thai and basic English covering both strengths and areas for improvement.
* **AI Output:** Produced a structured Code Review report categorized by the three goals from Lecture 06:
  1. **What Has Been Done Well:** Clear OOP hierarchy, centralized stat recalculation (`recalculateStats`), and safe resource/bounds checks.
  2. **Safe from Bugs:** Identified copy-paste error messages in `unequipWeapon(Shield)`, mana inconsistencies when leveling up an equipped `EldenRing`, and Javadoc mismatches in `Ring.java` and `Knight.java`.
  3. **Easy to Understand:** Pointed out magic numbers, variable name typos (`maxAccessrories`, `finalDamge`), and inconsistent formatting.
  4. **Ready for Change:** Suggested applying the DRY principle to `Sword` and `Shield` via a shared superclass and reducing `instanceof` checks in `recalculateStats()`.
* **Follow-up:** Requested the report in plain text/Markdown format (without PDF layout) for direct submission.