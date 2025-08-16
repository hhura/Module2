package entities.Animals.Carnivores;

import entities.Animals.Animal;

import lombok.Data;

@Data
public class Boa extends Animal  {
    public Boa() {
        this.weight = 15;
        this.speed = 1;
    }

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

    @Override
    public String toString() {
        return "Boa{" +
                "weight=" + weight +
                ", speed=" + speed +
                ", maxPerCell=" + maxPerCell +
                ", foodPerSatiety=" + foodPerSatiety +
                '}';
    }
}
