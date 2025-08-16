package entities.Animals;
import entities.Animals.Carnivores.Bear;
import entities.Animals.Carnivores.Boa;
import entities.Animals.Carnivores.Wolf;
import entities.Animals.Herbivores.*;
import entities.Animals.Hybrid.Duck;

import java.util.Random;

public class AnimalFactory {
    public static Random random = new Random();
    public static AnimalFactory animalFactory = new AnimalFactory();
    public Animal createAnimal(AnimalType animalType) {
        Animal animal = null;

        switch (animalType) {
            case BEAR:
                animal = new Bear();
                break;
            case BOA:
                animal = new Boa();
                break;
            case WOLF:
                animal = new Wolf();
                break;
            case DEER:
                animal = new Deer();
                break;
            case GOAT:
                animal = new Goat();
                break;
            case HORSE:
                animal = new Horse();
                break;
            case MOUSE:
                animal = new Mouse();
                break;
            case RABBIT:
                animal = new Rabbit();
                break;
            case CATERPILLAR:
                animal = new Сaterpillar();
                break;
            case DUCK:
                animal = new Duck();
                break;
            default:

        }
        return animal;
    }
    public  Animal getRandomAnimal() {
        AnimalType animalTypes = AnimalType.values()[random.nextInt(AnimalType.values().length)];
        return animalFactory.createAnimal(animalTypes);

    }
}
