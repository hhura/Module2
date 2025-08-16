package entities.Animals.Herbivores;

import entities.Animals.Animal;
import lombok.Data;


@Data
public class Horse extends Animal {
    @Override
    public void eat() {

    }

    @Override
    public void move() {

    }

    @Override
    public void multiply() {

    }

    @Override
    public void lifeCycle() {

    }

    public Horse() {
        this.weight = 400;
        this.speed = 4;
    }

    @Override
    public String toString() {
        return "Horse{" +
                "weight=" + weight +
                ", speed=" + speed +
                ", maxPerCell=" + maxPerCell +
                ", foodPerSatiety=" + foodPerSatiety +
                '}';
    }
}
