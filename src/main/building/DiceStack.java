package main.building;

import java.util.ArrayList;

import main.exceptions.runtime.InvalidLevelException;
import main.violations.RuleViolation;
import main.violations.ViolationList;

/**
 * It represents a stack of dice. DiceStacks maintain track of dice,
 * stack height, and rule violations.
 */

public class DiceStack {
    private ArrayList<Die> dice;
    private int height;
    private ViolationList violations;

    /**
     * Creates an empty DiceStack.
     */
    public DiceStack() {

        this.dice = new ArrayList<>();
        this.height = 0;
        this.violations = new ViolationList();
    }

    /**
     * Creates a copy of this given DiceStack.
     * This new stack has its own list of dice and violations.
     *
     * @param stackToCopy this stack to copy
     */
    public DiceStack(DiceStack stackToCopy) {
        
        dice = new ArrayList<>(stackToCopy.dice);
        height = stackToCopy.height;
        violations = new ViolationList(stackToCopy.violations);
    }

    /**
     * Adds a die to top of this stack.
     * Records a violation if stacking rules are broken.
     *
     * @param die this die to be added to this top of this stack
     */
    public void add(Die die) {

        if(!dice.isEmpty()){
            Die topDie = dice.get(dice.size() - 1);

            if(die.getFace() < topDie.getFace()) {
                violations.add(RuleViolation.DESCENDING_DICE);
            }
        }

        dice.add(die);
        height++;

        if(height > 6 ){
            violations.add(RuleViolation.STACK_OVERLARGE);
        }
    }

    /**
     * Checks if this stack is empty.
     *
     * @return true if there are no dice in this stack or false otherwise
     */
    public boolean isEmpty() {

        return dice.isEmpty();
    }

    /**
     * Checks if this stack has no rule violations.
     *
     * @return true if valid or false if there are any violations
     */
    public boolean isValid() {

        return !violations.hasViolations();
        
     }


    /**
     * Gets this die at this given level in this stack.
     *
     * @param level this level to check (1-based)
     * @return this die at this given level, or null if it doesn't exist
     */
    public Die getDie(int level) {

        if (level < 1 || level > dice.size()) {
            throw new InvalidLevelException("No Die present at level " + level + ".");
        }
        
        return dice.get(level - 1);
    }

    /**
     * Returns a new list of this dice in this stack.
     *
     * @return a new ArrayList containing this dice
     */
    public ArrayList<Die> getDice() {

        return new ArrayList<>(dice);
    }

    /**
     * Returns the number of dice currently in this DiceStack.
     *
     * @return this height of this stack
     */
    public int getHeight() {

        return height; 
    }

    /**
     * Returns a copy of this list of rule violations.
     *
     * @return a new ViolationList with the same violations
     */
    public ViolationList getViolations() {

        return new ViolationList(violations);
    }

     /**
     * Returns a string showing this dice in this stack.
     * Dice are portrayed in order from bottom to top, in square brackets.
     *
     * @return a string showing this dice in this stack
     */
    @Override
    public String toString() {

        if (dice.isEmpty()) {
            return "[]";
        }

        String result = "[";
        for (int i = 0; i < dice.size(); i++) {
            result += dice.get(i).toString();
            if (i < dice.size() - 1) {
                result += " ";
            }
        }
        result += "]";

        return result; 
    }
}