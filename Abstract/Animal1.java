 
package animal1;  
abstract class Animal { 
    public abstract void sound();
}
 
class Lion extends Animal {    
    public void sound() { 
        System.out.println("Lion runs!");
    }
}  
class Tiger extends Animal {    
    public void sound() {
        System.out.println("Tiger jumps!");
    }
} 
public class Animal1 {       
    public static void main(String[] args) {
        Animal lion = new Lion(); 
        lion.sound();   
        Animal tiger = new Tiger();
         
        tiger.sound();  
}
}    

    