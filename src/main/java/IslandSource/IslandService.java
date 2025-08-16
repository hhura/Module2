package IslandSource;
import entities.Animals.AnimalService;


public class IslandService {
public static AnimalService animalService = new AnimalService();
public static Island island = Island.getInstance();

    public static void islandStart(){
        island.initIsland();
        animalService.animalsStart();
        island.printIsland();

    }

}
