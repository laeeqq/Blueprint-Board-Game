package main.building;

import main.exceptions.runtime.InvalidDieFaceException;
import main.exceptions.runtime.InvalidDieMaterialException;

public class Die {
    private final Material material;
    private final int dieFace;

    public Die(String dieRepresentation) {
        String material = dieRepresentation.substring(0,1); 

        if (material.equals("W")) {
            this.material = Material.WOOD;
        } 
        
        else if (material.equals("R")) {
            this.material = Material.RECYCLED;
        } 
        
        else if (material.equals("G")) {
            this.material = Material.GLASS;
        } 
        
        else if (material.equals("S")) {
            this.material = Material.STONE;
        } 

        else {
            throw new InvalidDieMaterialException("Invalid die material: " + material + ".");
        }

        int face = Integer.parseInt(dieRepresentation.substring(1));
        if (face < 1 || face > 6) {
            throw new InvalidDieFaceException("Invalid die face: " + face + ".");
        }

        this.dieFace = face;
    }

    public Die(Material material, int dieFace) {

        if(material != Material.WOOD && material != Material.STONE && material != Material.RECYCLED && material != Material.GLASS){
            throw new InvalidDieMaterialException("Invalid die material: " + material + ".");
        }
        this.material = material;

        if (dieFace < 1 || dieFace > 6) {
            throw new InvalidDieFaceException("Invalid die face: " + dieFace + ".");
        }

        this.dieFace = dieFace;
    }

    public Material getMaterial() {
        return material;
    }

    public int getFace() {
        return dieFace;
    }

    @Override
    public String toString() {
        return material.name().charAt(0) + String.valueOf(dieFace);
    }

}
