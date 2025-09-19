package main.building;

import java.util.ArrayList;

import main.exceptions.checked.InvalidBuildingException;
import main.exceptions.runtime.InvalidLevelException;
import main.scorers.GlassScorer;
import main.scorers.RecycledScorer;
import main.scorers.StoneScorer;
import main.scorers.WoodScorer;
import main.space.Space;
import main.violations.RuleViolation;
import main.violations.ViolationList;

public class Building {

    private DiceStack[][] diceStacks;
    private int height;
    private boolean ValidBuilding;
    private int diceCount;
    private ViolationList violations;

    public static final int MAX_ROWS = 3;
    public static final int MAX_COLS = 2;

    private static final int MAX_STACK_HEIGHT = 6;

    private static final int NUM_DIRECTIONS = 4;
    private static final int GRID_MIN_BOUND = 0;
    private static final int FIRST_VALID_LEVEL = 1;
    private static final int LEVEL_OFFSET_ABOVE = 1;
    private static final int LEVEL_OFFSET_BELOW = -1;

    private static final int[] ROW_OFFSETS = { -1, 1, 0, 0 };  
    private static final int[] COL_OFFSETS = { 0, 0, -1, 1 };

    
    
    public Building() {
        diceStacks = new DiceStack[MAX_ROWS][MAX_COLS];
        for(int row = 0 ; row < 3; row ++){
            for (int column = 0; column < 2; column++){
                this.diceStacks[row][column] = new DiceStack();
            }
        }

        this.height = 0;
        this.ValidBuilding = true ;
        this.diceCount = 0 ;
        this.violations = new ViolationList();
    }

    public Building(Building buildingToCopy) {
        this.diceStacks = new DiceStack[MAX_ROWS][MAX_COLS];

        for(int row = 0; row < MAX_ROWS ; row ++){
            for(int column = 0; column < MAX_COLS ; column ++){
                this.diceStacks[row][column] = new DiceStack(buildingToCopy.diceStacks[row][column]);
            }
        }

        this.height = buildingToCopy.height;
        this.ValidBuilding = buildingToCopy.ValidBuilding;
        this.diceCount = buildingToCopy.diceCount;
        this.violations = new ViolationList(buildingToCopy.violations);
    }

    public void add(Die die, Space space) throws InvalidBuildingException {
        DiceStack stack = diceStacks[space.rowVal() - 1][space.colVal() - 1];

        stack.add(die);
        diceCount ++ ;
        height = Math.max(height, stack.getHeight());

        if (diceCount > MAX_STACK_HEIGHT) {
            violations.add(RuleViolation.BUILDING_OVERLARGE);
            ValidBuilding = false ;
        }

        if(!stack.isValid()){
            violations.addAll(stack.getViolations());
            ValidBuilding = false ;
        }

        if(!ValidBuilding){
            throw new InvalidBuildingException("Building has these violations: " + violations + ".");
        }

    }
    

    public void add(DiceStack stack, Space space) throws InvalidBuildingException  {
        DiceStack diceStack = diceStacks[space.rowVal() - 1][space.colVal() - 1];
    
        
        for (Die die : stack.getDice()) {
            diceStack.add(die);
        }
    
        
        diceCount += stack.getHeight();
        height = Math.max(height, diceStack.getHeight());
    
        
        if (!diceStack.isValid()) {
            violations.addAll(diceStack.getViolations());
            ValidBuilding = false;
        }
    
        if (diceStack.getHeight() > MAX_STACK_HEIGHT) {
            violations.add(RuleViolation.STACK_OVERLARGE);
            ValidBuilding = false;
        }
    
        if (diceCount > MAX_STACK_HEIGHT) {
            violations.add(RuleViolation.BUILDING_OVERLARGE);
            ValidBuilding = false;
        }
    
        
        if (!ValidBuilding) {
            throw new InvalidBuildingException("Building has these violations: " + violations + ".");
        }
    }


    public boolean isEmpty() {
        return diceCount == 0;
    }
    
    public boolean isValid() {
        
        return this.ValidBuilding ;
    }
    
    public Die getDie(Space space, int level) throws InvalidLevelException {
        DiceStack stack = diceStacks[space.rowVal() - 1][space.colVal() - 1];
    
        
        if (stack.isEmpty() || level < 1 || level > stack.getHeight()) {
            throw new InvalidLevelException("No die at level " + level + " at " + space + ".");
        }
    

        return stack.getDie(level);
    }
    
    
    public DiceStack getStack(Space space) {
        return new DiceStack(diceStacks[space.rowVal()-1][space.colVal()-1]);
    }

    public int getNumDice(){
        return diceCount ;
    }
    
    public int getHeight() {
        return height;
    }
    
    public ViolationList getViolations() {
        return new ViolationList(violations);
    }
    
    public ArrayList<Die> all(Material material) {
        ArrayList<Die> dieResult = new ArrayList<>();

        for (DiceStack[] row : diceStacks) {
            for (DiceStack stack : row) {
                for (Die die : stack.getDice()) {
                    if (die.getMaterial() == material) {
                        dieResult.add(die);
                    }
                }
            }
        }

        return dieResult;
    }
    
   public ArrayList<Die> allOnLevel(Material material, int level) {
    if (level < 1 || level > this.height) {
        throw new InvalidLevelException("Building has no die at level " + level + ".");
    }

    ArrayList<Die> leveledDie = new ArrayList<>();

    for (int row = 0; row < MAX_ROWS; row++) {
        for (int col = 0; col < MAX_COLS; col++) {
            DiceStack stack = diceStacks[row][col];

            if (stack.getHeight() < level) {
                continue; 
            }

            Die die = stack.getDie(level);
            if (die.getMaterial() == material) {
                leveledDie.add(die);
            }
        }
    }

    return leveledDie;
}
    
    public ArrayList<Die> allAdjacentTo(Material material) {
        ArrayList<Die> adjacentDice = new ArrayList<>();
    
        for (int row = 0; row < MAX_ROWS; row++) {
            for (int col = 0; col < MAX_COLS; col++) {
                DiceStack dieStack = diceStacks[row][col];
                if (dieStack == null) continue;
    
                for (int level = 1; level <= dieStack.getHeight(); level++) {
                    Die die = dieStack.getDie(level);
                    if (die != null && die.getMaterial() == material) {
                        addAdjacentDice(adjacentDice, row, col, level);
                    }
                }
            }
        }
    
        return adjacentDice;
    }
    
    

private void addAdjacentDice(ArrayList<Die> result, int row, int col, int level) {
    
    for (int i = 0; i < NUM_DIRECTIONS; i++) {
        int newRow = row + ROW_OFFSETS[i];
        int newCol = col + COL_OFFSETS[i];

        if (newRow >= GRID_MIN_BOUND && newRow < MAX_ROWS && newCol >= GRID_MIN_BOUND && newCol < MAX_COLS) {
            DiceStack neighborStack = diceStacks[newRow][newCol];
            if (neighborStack != null && level >= FIRST_VALID_LEVEL && level <= neighborStack.getHeight()) {
                Die neighborDie = neighborStack.getDie(level);
                if (neighborDie != null) {
                    result.add(neighborDie);
                }
            }
        }
    }

    DiceStack currentStack = diceStacks[row][col];
    if (currentStack != null) {
        
        if (level + LEVEL_OFFSET_BELOW >= FIRST_VALID_LEVEL) {
            Die below = currentStack.getDie(level + LEVEL_OFFSET_BELOW);
            if (below != null) {
                result.add(below);
            }
        }

        
        if (level + LEVEL_OFFSET_ABOVE <= currentStack.getHeight()) {
            Die above = currentStack.getDie(level + LEVEL_OFFSET_ABOVE);
            if (above != null) {
                result.add(above);
            }
        }
    }
}

 
    public RecycledScorer recycledScorer() {
        return new RecycledScorer(this);
    }

    public StoneScorer stoneScorer() {
        return new StoneScorer(this);
    }

    public GlassScorer glassScorer() {
        return new GlassScorer(this);
    }

    public WoodScorer woodScorer() {
        return new WoodScorer(this);
    }

}