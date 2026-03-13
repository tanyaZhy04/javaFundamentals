package module4.Dog;

public class Main {
    public static void main(String[] args) {
        Dog[] dogs = new Dog[3];
        boolean hasTheSameName;
        dogs[0] = new Dog();
        dogs[1] = new Dog("Muhtar", Breed.SHEPHERD, 5);
        dogs[2] = new Dog("Black", Breed.HOUND, 4);

        hasTheSameName = !(dogs[0].getName() != dogs[1].getName() &&
                dogs[1].getName() != dogs[2].getName() &&
                dogs[0].getName() != dogs[2].getName());
        System.out.println(hasTheSameName ? "There are dogs with the same name" : "There isn't any dog with the same name");

        Dog eldest = findEldest(dogs);
        System.out.println("Oldest dog:\nName: " + eldest.getName() + "\nBreed: " + eldest.getBreed());
    }

    static Dog findEldest(Dog[] ds) {
        Dog e = ds[0];
        for (Dog d : ds) {
            if (d.getAge() > e.getAge()) e = d;
        }
        return e;
    }


}
