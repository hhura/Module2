package entities.Animals;

import IslandSource.Island;
import entities.Plants.Plant;

import java.util.Random;

public class AnimalService {
    public static  AnimalFactory animalFactory = new AnimalFactory();
    public static Plant plant = new Plant();
    public static Random random = new Random();
    public static Island island = Island.getInstance();

    public void animalsStart(){
        System.out.println("sasdasdasdasdasd");
        for (int i = 0; i < 100; i++) {
            int x = random.nextInt(10);
            int y = random.nextInt(10);
            island.getCordinate(x,y).addAnimal(animalFactory.getRandomAnimal());
            island.getCordinate(x,y).addPlant(plant);
        }
    }
}
