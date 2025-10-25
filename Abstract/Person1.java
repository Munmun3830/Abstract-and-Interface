package person1; 
abstract class Person {
    public abstract void eat();
    public abstract void exercise();
}

class Athlete extends Person {
    @Override
    public void eat() {
        System.out.println("Athlete: Eats healthy and stays active.");
    }

    @Override
    public void exercise() {
        System.out.println("Athlete: Practices daily for better performance.");
    }
}

class CouchPotato extends Person {
    @Override
    public void eat() {
        System.out.println("Couch Potato: Loves junk food.");
    }

    @Override
    public void exercise() {
        System.out.println("Couch Potato: Spends most of the time watching TV.");
    }
}

public class Person1 {
    public static void main(String[] args) {
        Person athlete = new Athlete();
        Person couchPotato = new CouchPotato();

        athlete.eat();
        athlete.exercise();

        couchPotato.eat();
        couchPotato.exercise();
    }
}