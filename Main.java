// Create Interface
interface Vehicle{
    //Initialize the methods
    void start();
    void stop();
}
// Base Class
class Car implements Vehicle{
    // Implement the start method
    public void start(){
        System.out.println("A Car uses a key to start");
    }
    public void stop(){
        System.out.println("Car stops using brakes");
    }
}
// Bike
class Bike implements Vehicle{
    public void start(){
        System.out.println("A Bike uses pedal power to start");
    }
    public void stop(){
        System.out.println("Bike stops using brakes");
    }
}
// Main class
class Main{
    public static void main(String[] args){
        // Polymorphism: reference of interface, object of classes
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();
        v1.start();
        v1.stop();
        System.out.println("----");
        v2.start();
        v2.stop();
    }
}