package entities.Animals.Herbivores;

import entities.Animals.Animal;
import entities.Animals.LifeCycleType;
import lombok.Data;

import java.util.Random;

@Data
public class Rabbit extends Animal  {

    @Override
    public void eat() {

    }

    @Override
    public void move() {

    }protected LifeCycleType randomMoveAnimal() {
        Random random = new Random();
        LifeCycleType cycleType = LifeCycleType.values()[random.nextInt(LifeCycleType.values().length)];
        return cycleType;
    }

    @Override
    public void multiply() {

    }

    @Override
    public void lifeCycle() {
        randomMoveAnimal();
        randomMoveAnimal();
        randomMoveAnimal();
    }

    public Rabbit() {
        this.weight = 2;
        this.speed = 2;
    }

    @Override
    public String toString() {
        return "Rabbit{" +
                "weight=" + weight +
                ", speed=" + speed +
                ", maxPerCell=" + maxPerCell +
                ", foodPerSatiety=" + foodPerSatiety +
                '}';
    }
}
