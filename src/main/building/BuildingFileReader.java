package main.building;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import main.exceptions.checked.InvalidBuildingException;
import main.logging.SimpleLogger;
import main.space.Col;
import main.space.Row;
import main.space.Space;

public class BuildingFileReader {

    public BuildingFileReader() {

    }

    public static Building load(String filepath, SimpleLogger simpleLogger) throws FileNotFoundException, InvalidBuildingException {
        Scanner fileScanner = new Scanner(new File(filepath));
        Building building = new Building();
        int currentRow = -1;
    
        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine().trim();
    
            if (!line.isEmpty()) {
                if (line.startsWith("[row.")) {
                    currentRow = Character.getNumericValue(line.charAt(5));
                } else if (line.startsWith("col.")) {
                    String[] parts = line.split("=", 2);
                    int column = Integer.parseInt(parts[0].replaceAll("[^0-9]", ""));
                    String[] diceTokens = parts[1].replace("\"", "").trim().split(" ");
    
                    int level = 1;
                    for (String token : diceTokens) {
                        if (!token.isEmpty()) {
                            Space space = Space.from(Row.at(currentRow), Col.at(column));
                            Die die = new Die(token);
    
                            try {
                                building.add(die, space);
                            } catch (InvalidBuildingException exception) {
                                String message = String.format("Error when adding %s at [%d,%d] to level %d. %s",die,space.rowVal(),space.colVal(),level,exception.getMessage());
                                simpleLogger.log(message);
                            }
    
                            level++;
                        }
                    }
                }
            }
        }
    
        fileScanner.close();
    
       
        if (!building.isValid()) {
            throw new InvalidBuildingException("Loaded building is invalid.");
        }
    
        return building;
    }
}
    
