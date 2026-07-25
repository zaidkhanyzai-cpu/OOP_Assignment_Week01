public class Main {
    public static void main(String[] args) {
        Car car1 = new Car();
        Car car2 = new Car();

        car1.setDetails("BMW", "Black");
        car2.setDetails("Tesla", "Red");

        car1.moveFast(); 

        car1.startEngine();
        car1.moveFast();
        car1.moveFast();
        car1.activateTurbo(); 
        car1.displayState();

        car2.startEngine();
        car2.displayState();
    }
}