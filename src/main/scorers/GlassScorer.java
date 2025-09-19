package main.scorers;

import java.util.ArrayList;

import main.building.Building;
import main.building.Die;
import main.building.Material;

public class GlassScorer extends Scorer {
    

    public GlassScorer(Building building) {
        super(building);
    }

    @Override
    public MaterialScore score() {

        int total = 0;
                
        ArrayList<Die> glassDice = all(Material.GLASS);

        for (Die die : glassDice) {
            total += die.getFace();  
        
        }
         return new MaterialScore(Material.GLASS,total);
    }
}
