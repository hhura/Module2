package entities.Animals.Herbivores;

import entities.Animals.Animal;
import lombok.Data;


@Data
public class Deer extends Animal  {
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

    public Deer() {
        this.weight = 300;
        this.speed = 4;
    }

    @Override
    public String toString() {
        return "Deer{" +
                "weight=" + weight +
                ", speed=" + speed +
                ", maxPerCell=" + maxPerCell +
                ", foodPerSatiety=" + foodPerSatiety +
                '}';
    }
}
