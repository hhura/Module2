package entities.Animals.Herbivores;

import entities.Animals.Animal;
import lombok.Data;


@Data
public class Сaterpillar extends Animal {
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

    public Сaterpillar() {
        this.weight = 0.01F;
        this.speed = 0;
    }

    @Override
    public String toString() {
        return "Сaterpillar{" +
                "weight=" + weight +
                ", speed=" + speed +
                ", maxPerCell=" + maxPerCell +
                ", foodPerSatiety=" + foodPerSatiety +
                '}';
    }
}
