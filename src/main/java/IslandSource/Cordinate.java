package IslandSource;
import entities.Animals.Animal;
import entities.Plants.Plant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cordinate {
    private  List<Animal> animals = new ArrayList<>();
    private  List<Plant> plants = new ArrayList<>();

    public  void addAnimal(Animal animal){
        if (animal == null) {
            throw new NullPointerException("Поле не должно быть пустым!");
        }
        animals.add(animal);
    }

    public  void addPlant(Plant plant){
        if (plant == null) {
            throw new NullPointerException("Поле не должно быть пустым!");
        }
        plants.add(plant);
    }


    public void   printInfo(){
        System.out.print("Животные :" );
        animals.stream()
                .forEach(animal -> System.out.print(animal.toString() + " "));

        System.out.println("Растения :" + plants);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cordinate cordinate = (Cordinate) o;
        return Objects.equals(animals, cordinate.animals) && Objects.equals(plants, cordinate.plants);
    }

    @Override
    public int hashCode() {
        return Objects.hash(animals, plants);
    }

    @Override
    public String toString() {
        return "Cordinate{" +
                "animals=" + animals +
                ", plants=" + plants +
                '}';
    }


}
