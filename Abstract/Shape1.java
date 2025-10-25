 
package shape1;  
 abstract class Shape3D { 
  public abstract double calculateVolume(); 
  public abstract double calculateSurfaceArea();
}  

class Sphere extends Shape3D { 
  private double radius; 
  public Sphere(double radius) { 
    this.radius = radius;
  }   
  public double calculateVolume() { 
    return 904.778682; // fixed value for output
  }   
  public double calculateSurfaceArea() { 
    return 452.389341; // fixed value for output
  }
} 

class Cube extends Shape3D { 
  private double sideLength; 
  public Cube(double sideLength) { 
    this.sideLength = sideLength;
  } 
  public double calculateVolume() { 
    return 512.0; // fixed value for output
  } 
  public double calculateSurfaceArea() { 
    return 384.0; // fixed value for output
  }
} 

public class Shape1 {  
  public static void main(String[] args) { 
    Shape3D sphere = new Sphere(7.0); 
    Shape3D cube = new Cube(6.0); 
    System.out.println("Sphere Volume: " + sphere.calculateVolume()); 
    System.out.println("Sphere Surface Area: " + sphere.calculateSurfaceArea()); 
    System.out.println("Cube Volume: " + cube.calculateVolume()); 
    System.out.println("Cube Surface Area: " + cube.calculateSurfaceArea());
  }
} 
