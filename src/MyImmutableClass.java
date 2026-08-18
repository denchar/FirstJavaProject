import java.util.ArrayList;
import java.util.List;

public final class MyImmutableClass {
    private final List<Animal> animalList;

    public MyImmutableClass(List<Animal> myAnimalList) {
        ArrayList<Animal> list = new ArrayList<Animal>();
        for (Animal animal : myAnimalList) {
            list.add(new Animal(animal.getAnimalName()));
        }
        this.animalList = list;
    }


    public List<Animal> getAnimalList() {
        ArrayList<Animal> list = new ArrayList<Animal>();
        for (Animal animal : this.animalList) {
            list.add(new Animal(animal.getAnimalName()));
        }
        return list;
    }
}
