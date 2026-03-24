package module4.Dog;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Dog[] dogs = new Dog[4];
        int hasTheSameNameCount = 0;
        dogs[0] = new Dog();
        dogs[1] = new Dog("Muhtar", Breed.SHEPHERD, 5);
        dogs[2] = new Dog("Black", Breed.HOUND, 4);

        dogs[3] = new Dog();
        dogs[3].inputDog();

        for (int i = 0; i < dogs.length - 1 ; i++) {
            for (int j = i + 1; j < dogs.length; j++) {
                if(dogs[i].getName().equals(dogs[j].getName())) hasTheSameNameCount++;
            }
        }
        System.out.printf("There %s %d dog%s with the same name\n", hasTheSameNameCount > 1?"are":"is",
                hasTheSameNameCount, (hasTheSameNameCount > 1)?"s":"");

        Dog eldest = findEldest(dogs);
        System.out.println("Oldest dog:\nName: " + eldest.getName() +
                            "\nBreed: " + eldest.getBreed() +
                            "\nAge: " + eldest.getAge());
    }

    static Dog findEldest(Dog[] ds) {
        Dog e = ds[0];
        for (Dog d : ds) {
            if (d.getAge() > e.getAge()) e = d;
        }
        return e;
    }


}
