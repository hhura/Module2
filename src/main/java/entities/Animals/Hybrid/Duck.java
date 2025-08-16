package entities.Animals.Hybrid;

import entities.Animals.Animal;

import lombok.Data;
@Data
public class Duck extends Animal {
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

    public Duck() {
        this.weight = 1;
        this.speed = 4;
    }

    @Override
    public String toString() {
        return "Duck{" +
                "weight=" + weight +
                ", speed=" + speed +
                ", maxPerCell=" + maxPerCell +
                ", foodPerSatiety=" + foodPerSatiety +
                '}';
    }
}
