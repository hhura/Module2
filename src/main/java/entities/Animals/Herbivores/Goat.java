package entities.Animals.Herbivores;
import entities.Animals.Animal;
import lombok.Data;


@Data
public class Goat extends Animal  {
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

    public Goat() {
        this.weight = 60;
        this.speed = 3;
    }

    @Override
    public String toString() {
        return "Goat{" +
                "weight=" + weight +
                ", speed=" + speed +
                ", maxPerCell=" + maxPerCell +
                ", foodPerSatiety=" + foodPerSatiety +
                '}';
    }
}
