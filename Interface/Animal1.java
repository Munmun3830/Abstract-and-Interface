 
package animal1; 
  interface Animal { 
    void bark();
} 
  class Dog implements Animal { 
    @Override
    public void bark() { 
        System.out.println("Dog is barking!");
    }
}

public class Animal1 { 
    public static void main(String[] args) {
      Dog dog = new Dog(); 
        dog.bark();
    }
    
}
