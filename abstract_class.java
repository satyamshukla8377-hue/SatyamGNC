import java.util.Scanner

abstract class Vehicle{
    //Abstract method (does not have a body)
    abstract void start();
    //Concrete method (has a body)
    void fueltype(){
        System.out.println("Petrol/Diesel");
    }
}
//Subclass (Car) that extends the abstract class (Vehicle)
class Car extends Vehicle{
    //Implementing the abstract method 
    void start(){
        System.out.println("Car is starting with key");
    }
}