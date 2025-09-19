package main.scorers;

import java.util.ArrayList;

import main.building.Building;
import main.building.Die;
import main.building.Material;

/**
 * CustomScorer awards points by adding the face values of STONE dice,
 * but ONLY if there is atleast one STONE die on both level 2 and level 3.
 * 
 * Any STONE die on other levels apart of levels 2 and 3 is ignored in scoring.
 */
public class CustomScorer extends Scorer {

    public CustomScorer(Building building) {
        super(building);
    }

    @Override
    public MaterialScore score() {
        int maxHeight = getBuilding().getHeight();
        
        if (maxHeight < 3) {
            return new MaterialScore(Material.STONE, 0);
        }

        ArrayList<Die> level2Stones = allOnLevel(2, Material.STONE);
        ArrayList<Die> level3Stones = allOnLevel(3, Material.STONE);

       
        if (level2Stones.isEmpty() || level3Stones.isEmpty()) {
            return new MaterialScore(Material.STONE, 0);
        }

        int total = 0;

       
        for (Die die : level2Stones) {
            total += die.getFace();
        }

        for (Die die : level3Stones) {
            total += die.getFace();
        }

        return new MaterialScore(Material.STONE, total);
    }
}
