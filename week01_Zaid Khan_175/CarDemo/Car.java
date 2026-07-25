public class Car {
    
    private String brand;
    private String color;
    private int speed;
    private boolean engineOn;
    private int fuelLevel;      
    private boolean turboMode;   

    public Car() {
        this.brand = "Unknown";
        this.color = "Unpainted";
        this.speed = 0;
        this.engineOn = false;
        this.fuelLevel = 100;
        this.turboMode = false;
    }

    public void setDetails(String brand, String color) {
        this.brand = brand;
        this.color = color;
    }

    public void startEngine() {
        if (this.fuelLevel > 0) {
            this.engineOn = true;
            System.out.println(this.brand + " engine started.");
        } else {
            System.out.println("Cannot start engine: Out of fuel!");
        }
    }

    public void stopEngine() {
        this.speed = 0;
        this.engineOn = false;
        this.turboMode = false;
        System.out.println(this.brand + " engine stopped.");
    }

    public void moveFast() {
        if (!engineOn) {
            System.out.println("Cannot accelerate: Engine is OFF!");
            return;
        }
        this.speed += 40;
        this.fuelLevel -= 10;
        System.out.println(this.brand + " accelerated fast. Speed: " + this.speed + " km/h");
    }

    public void moveSlow() {
        if (!engineOn) {
            System.out.println("Engine is OFF!");
            return;
        }
        this.speed = Math.max(0, this.speed - 20);
        System.out.println(this.brand + " slowed down. Speed: " + this.speed + " km/h");
    }

    public void turnLeft() {
        System.out.println(this.brand + " turned left.");
    }

    public void turnRight() {
        System.out.println(this.brand + " turned right.");
    }

   
    public void activateTurbo() {
        if (engineOn && speed > 50) {
            this.turboMode = true;
            this.speed += 60;
            System.out.println(" TURBO ACTIVATED! " + this.brand + " rocketed to " + this.speed + " km/h!");
        } else {
            System.out.println("Turbo failed: Must be driving over 50 km/h with engine ON.");
        }
    }

    public void displayState() {
        System.out.println("--- " + this.brand + " State ---");
        System.out.println("Color: " + this.color);
        System.out.println("Speed: " + this.speed + " km/h");
        System.out.println("Engine: " + (this.engineOn ? "ON" : "OFF"));
        System.out.println("Fuel Level: " + this.fuelLevel + "%");
        System.out.println("Turbo Mode: " + (this.turboMode ? "ON" : "OFF"));
        System.out.println();
    }
}