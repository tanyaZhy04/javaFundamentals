package module9;

public abstract class Person implements Cloneable{
   private FullName fullName;
   private int age;

    public Person(FullName fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }

    public abstract String activity();

    public String info(){
        return "First name: %s, Last name: %s, Age: %d".formatted(fullName.firstName, fullName.lastName, age);
    }

    @Override
    public Person clone(){
        try {
            Person clonedPerson = (Person) super.clone();
            clonedPerson.fullName = this.fullName.clone();
            return clonedPerson;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public FullName getFullName() {
        return fullName;
    }

    public void setFullName(FullName fullName) {
        this.fullName = fullName;
    }

    public static class FullName implements Cloneable {
        private String firstName;
        private String lastName;

        public FullName(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        @Override
        public FullName clone(){
            try {
                return (FullName) super.clone();
            } catch (CloneNotSupportedException e) {
                return null;
            }
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }
    }
}
