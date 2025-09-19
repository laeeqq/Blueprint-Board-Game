package test.mytests;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import main.building.Building;
import main.building.Die;
import main.building.Material;
import main.scorers.CustomScorer;
import main.space.Col;
import main.space.Row;
import main.space.Space;

public class CustomScorerTests {

    /**
     *  STONE only on level 2 → Score should be 0.
     */
    @Test
    public void testOnlyStoneOnLevel2_scoresZero() {
        assertDoesNotThrow(() -> {
            Building building = new Building();
            Space s = Space.from(Row.at(1), Col.at(1));
            
            // Add a WOOD die to level 1
            building.add(new Die(Material.WOOD, 1), s);             // Level 1
            building.add(new Die(Material.STONE, 4), s);            // Level 2
            building.add(new Die(Material.GLASS,5),s);              // level 3

            // Score the building using CustomScorer
            CustomScorer scorer = new CustomScorer(building);

            // Assert score should be 0 since level 3 STONE is missing
            assertEquals(0, scorer.score().getScore());
        });
    }

    /**
     * Test case with only one stone dice in level 3
     * Therefore they should return zero as level 2 stone dice is missing
     */
    @Test
    public void testOnlyStoneOnLevel3_scoresZero() {
        assertDoesNotThrow(() -> {
            Building building = new Building();
            Space s = Space.from(Row.at(1), Col.at(1));
            
            building.add(new Die(Material.GLASS, 1), s);            
            building.add(new Die(Material.WOOD, 3), s);             
            building.add(new Die(Material.STONE, 6), s);  
            
            // Score the building using CustomScorer
            CustomScorer scorer = new CustomScorer(building);

            // Assert score should be 0 since level 2 STONE is missing
            assertEquals(0, scorer.score().getScore());
        });
    }

    /**
     *  Test case with stone on both levels 2 and 3 
     * Should return face value sum from level 2+ 3 -> 5 (level 2) + 4 (level 3) = 9
     */
    @Test
    public void testStoneOnLevels2And3_scoresCorrectly() {
        assertDoesNotThrow(() -> {
            Building building = new Building();
            Space s = Space.from(Row.at(1), Col.at(1));

            building.add(new Die(Material.WOOD, 2), s);             
            building.add(new Die(Material.STONE, 3), s);            
            building.add(new Die(Material.STONE, 5), s);   
            
            // Score the building using CustomScorer
            CustomScorer scorer = new CustomScorer(building);

            // Assert score is 3 + 5 = 8
            assertEquals(8, scorer.score().getScore());
        });
    }

    /**
     * Test case with STONE on levels 2,3 and 4
     * 
     * The fourth level should be skipped because we only care about stone in level 2 and 3
     * 
     * Should return the sum of the stone face values on only levels 2 and 3 -> 3 (L2) + 2 (L3) = 5 
     */
    @Test
    public void testStoneOnLevel2And3And4_scoresByCondition() {
        assertDoesNotThrow(() -> {
            Building building = new Building();
            Space s = Space.from(Row.at(1), Col.at(1));

            building.add(new Die(Material.GLASS, 1), s);            
            building.add(new Die(Material.STONE, 2), s);            
            building.add(new Die(Material.STONE, 3), s);            
            
            //Added a fourth level with a stone dice to check if the face value on the stone dice is added or skipped.
            building.add(new Die(Material.STONE, 6), s);            // Level 4

            // Score the building using CustomScorer
            CustomScorer scorer = new CustomScorer(building);

            // Assert only level 2 and 3 STONE are counted: 2 + 3 = 5
            assertEquals(5, scorer.score().getScore());
        });
    }
}
