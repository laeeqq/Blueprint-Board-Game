package main.scorers;

import java.util.ArrayList;

import main.building.Building;
import main.building.Die;
import main.building.Material;
import main.exceptions.runtime.InvalidLevelException;

public abstract class Scorer {

    private final Building building;

    public Scorer(Building building) {
        this.building = building;
    }

    public ArrayList<Die> all(Material material) {
        return building.all(material);
    }

    public int count(Material material) {
        return all(material).size();
    }

    public ArrayList<Die> allOnLevel(int level, Material material) {
        return building.allOnLevel(material, level);
    }

    public ArrayList<Die> allOnLevel(int level) {
        if (level < 1 || level > building.getHeight()) {
            throw new InvalidLevelException("Building has no die at level " + level + ".");
        }

        ArrayList<Die> result = new ArrayList<>();
        for (Material material : Material.values()) {
            result.addAll(allOnLevel(level, material));
        }

        return result;
    }

    public ArrayList<Die> allAdjacentTo(Material material) {
        return building.allAdjacentTo(material);
    }

    public Building getBuilding() {
        return building;
    }

    public abstract MaterialScore score();
}
