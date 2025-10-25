 package animal2;

abstract class Animal {
    public abstract void eat();
    public abstract void sleep();
}

class Lion extends Animal {
    @Override
    public void eat() {
        System.out.println("Lion hunts for food.");
    }
    @Override
    public void sleep() {
        System.out.println("Lion rests under a big tree.");
    }
}

class Tiger extends Animal {
    @Override
    public void eat() {
        System.out.println("Tiger roams in the jungle.");
    }
    @Override
    public void sleep() {
        System.out.println("Tiger sleeps near the river.");
    }
}

class Deer extends Animal {
    @Override
    public void eat() {
        System.out.println("Deer runs fast when scared.");
    }
    @Override
    public void sleep() {
        System.out.println("Deer sleeps peacefully at night.");
    }
}

public class Animal2 {
    public static void main(String[] args) {
        Animal lion = new Lion();
        Animal tiger = new Tiger();
        Animal deer = new Deer();

        lion.eat();
        lion.sleep();
        System.out.println();

        tiger.eat();
        tiger.sleep();
        System.out.println();

        deer.eat();
        deer.sleep();
    }
}
