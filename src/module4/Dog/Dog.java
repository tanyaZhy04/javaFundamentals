package module4.Dog;

import inputCheckException.InputChecker;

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

    public void inputDog(){
        this.name = InputChecker.inputString("Input dog's name: ");
        this.breed = InputChecker.inputFromEnum("Input dog's breed:", Breed.class);
        setAge(InputChecker.inputInteger("Input dog's age:"));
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

    public void setAge(int age) {
        while(age < 0) age = InputChecker.inputInteger("Dog's mustn't be less then 0 year old!\nInput dog's age:");
        this.age = age;
    }
}

