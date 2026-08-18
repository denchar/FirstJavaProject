
import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {

        Animal one = new Animal("animalOneName");
        Animal second = new Animal("animalSecondName");
        ArrayList<Animal> arrayList = new ArrayList<>(List.of(one, second));

        MyImmutableClass myImmutableClass = new MyImmutableClass(arrayList);

        arrayList.addAll(List.of(second, one));
        myImmutableClass.getAnimalList().get(0).setAnimalName("Изменено");

        for (int i = 0; i < myImmutableClass.getAnimalList().size(); i++) {
            System.out.println(myImmutableClass.getAnimalList().get(i).getAnimalName());
        }
    }

}
