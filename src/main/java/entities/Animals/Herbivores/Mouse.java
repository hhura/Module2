package entities.Animals.Herbivores;

import entities.Animals.Animal;
import lombok.Data;


@Data
public class Mouse extends Animal {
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

    public Mouse() {
        this.weight = 0.05F;
        this.speed = 1;
    }

    @Override
    public String
    toString() {
        return "Mouse{" +
                "weight=" + weight +
                ", speed=" + speed +
                ", maxPerCell=" + maxPerCell +
                ", foodPerSatiety=" + foodPerSatiety +
                '}';
    }
}
