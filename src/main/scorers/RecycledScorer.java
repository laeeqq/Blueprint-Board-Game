package main.scorers;

import main.building.Building;
import main.building.Material;

public class RecycledScorer extends Scorer {

    private static final int ONE_RECYCLED_DICE_SCORE = 2;
    private static final int TWO_RECYCLED_DICE_SCORE = 5;
    private static final int THREE_RECYCLED_DICE_SCORE = 10;
    private static final int FOUR_RECYCLED_DICE_SCORE = 15;
    private static final int FIVE_RECYCLED_DICE_SCORE = 20;
    private static final int SIX_OR_MORE_RECYCLED_DICE_SCORE = 30;

    public RecycledScorer(Building building) {
        super(building);
    }

    public MaterialScore score() {
        int recycledTotalScore = 0;

        int recycledScoreCount = count(Material.RECYCLED); 

        if (recycledScoreCount == 1) {
            recycledTotalScore = ONE_RECYCLED_DICE_SCORE;
        } else if (recycledScoreCount == 2) {
            recycledTotalScore = TWO_RECYCLED_DICE_SCORE;
        } else if (recycledScoreCount == 3) {
            recycledTotalScore = THREE_RECYCLED_DICE_SCORE;
        } else if (recycledScoreCount == 4) {
            recycledTotalScore = FOUR_RECYCLED_DICE_SCORE;
        } else if (recycledScoreCount == 5) {
            recycledTotalScore = FIVE_RECYCLED_DICE_SCORE;
        } else if (recycledScoreCount >= 6) {
            recycledTotalScore = SIX_OR_MORE_RECYCLED_DICE_SCORE;
        }

        return new MaterialScore(Material.RECYCLED, recycledTotalScore);
    }
}
