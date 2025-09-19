package main.scorers;

import java.util.ArrayList;

import main.building.Building;
import main.building.Die;
import main.building.Material;

public class WoodScorer extends Scorer {

    private static final int POINTS_PER_ADJACENTDIE = 2;

    public WoodScorer(Building building) {
        super(building);
    }

    @Override
    public MaterialScore score() {
        if (!all(Material.WOOD).isEmpty()) {
            ArrayList<Die> adjacentDice = allAdjacentTo(Material.WOOD);
            int woodAdjacentCount = adjacentDice.size() * POINTS_PER_ADJACENTDIE;
            return new MaterialScore(Material.WOOD, woodAdjacentCount);
        }

        return new MaterialScore(Material.WOOD, 0);
    }
}
