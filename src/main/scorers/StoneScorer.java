package main.scorers;

import java.util.ArrayList;

import main.building.Building;
import main.building.Die;
import main.building.Material;

public class StoneScorer extends Scorer {

    private static final int LEVEL_1_PTS = 2;
    private static final int LEVEL_2_PTS = 3;
    private static final int LEVEL_3_PTS = 5;
    private static final int LEVEL_4_AND_ABOVE_PTS = 8;

    public StoneScorer(Building building) {
        super(building);
    }

    @Override
    public MaterialScore score() {
        int score = 0;
        Building building = getBuilding();
        int height = building.getHeight();

        for (int level = 1; level <= height; level++) {
            ArrayList<Die> dice = building.allOnLevel(Material.STONE, level);
            int count = dice.size();

            if (level == 1) {
                score += LEVEL_1_PTS * count;
            } else if (level == 2) {
                score += LEVEL_2_PTS * count;
            } else if (level == 3) {
                score += LEVEL_3_PTS * count;
            } else {
                score += LEVEL_4_AND_ABOVE_PTS * count;
            }
        }

        return new MaterialScore(Material.STONE, score);
    }
}
