package entities.Animals.Carnivores;

import entities.Animals.Animal;

public class Bear extends Animal {


    public Bear() {
        this.weight = 500;
        this.speed = 2;

    }


    @Override
    public void lifeCycle() {


    }

    @Override
    public void multiply() {
        System.out.println("медведь длеает джага джага");

    }

    @Override
    public void move() {
        System.out.println("Медведь пошел");
    }

   @Override
    public void eat() {
       System.out.println("Медведь кушает ");
    }

    @Override
    public String toString() {
        return "Bear{" +
                "weight=" + weight +
                ", speed=" + speed +
                ", maxPerCell=" + maxPerCell +
                ", foodPerSatiety=" + foodPerSatiety +
                '}';
    }
}

