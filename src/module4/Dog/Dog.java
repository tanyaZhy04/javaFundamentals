package module4.Dog;

public class Dog {
    private String name;
    private Breed breed;
    private int age;

    public Dog(){
        this.name = "None";
        this.breed = Breed.MONGREL;
        this.age = -1;
    }
    public Dog(String name, Breed breed, int age) {
        this.name = name;
        this.breed = breed;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public Breed getBreed() {
        return breed;
    }

    public int getAge() {
        return age;
    }
}

