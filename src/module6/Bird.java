package module6;

public abstract class Bird {

    private String feathers;
    private boolean layEggs;

    public Bird(String feathers, boolean layEggs) {
        this.feathers = feathers;
        this.layEggs = layEggs;
    }

    protected abstract void fly();
}

class FlyingBird extends Bird{
    @Override
    protected void fly() {
        System.out.printf("The bird '%s' is flying!\n", this.getClass().getSimpleName());
    }

    public FlyingBird(String feathers, boolean layEggs) {
        super(feathers, layEggs);
    }
}
class NonFlyingBird extends Bird{
    @Override
    protected void fly() {
        System.out.printf("The bird '%s' can not fly!\n", this.getClass().getSimpleName());
    }

    public NonFlyingBird(String feathers, boolean layEggs) {
        super(feathers, layEggs);
    }
}

class Eagle extends FlyingBird{
    public Eagle(String feathers, boolean layEggs) {
        super(feathers, layEggs);
    }
}
class Swallow extends FlyingBird{
    public Swallow(String feathers, boolean layEggs) {
        super(feathers, layEggs);
    }
}
class Penguin extends NonFlyingBird{
    public Penguin(String feathers, boolean layEggs) {
        super(feathers, layEggs);
    }
}
class Kiwi extends NonFlyingBird{
    public Kiwi(String feathers, boolean layEggs) {
        super(feathers, layEggs);
    }
}

class MainBird{
    public static void main(String[] args) {
        Bird[] birds = new Bird[]{
                new Eagle("Hard", true),
                new Swallow("for swift flying", true),
                new Penguin("like scales", true),
                new Kiwi("like pelage", true)
        };
        for (Bird b:birds) {
            b.fly();
        }
    }
}
