package entities.Animals.Carnivores;

import entities.Animals.Animal;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class Wolf extends Animal  {
    @Override
    public void lifeCycle() {

    }

    @Override
    public void multiply() {

    }

    @Override
    public void move() {

    }

    @Override
    public void eat() {

    }

    public Wolf() {
        this.weight = 50;
        this.speed = 3;
    }

    @Override
    public String toString() {
        return "Wolf{" +
                "weight=" + weight +
                ", speed=" + speed +
                ", maxPerCell=" + maxPerCell +
                ", foodPerSatiety=" + foodPerSatiety +
                '}';
    }
}
