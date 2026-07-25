public class Calculator {
    
    private double num1;
    private double num2;
    private double result;

    
    public Calculator() {
        this.num1 = 0;
        this.num2 = 0;
        this.result = 0;
    }

    public void setNumbers(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

   
    public double add() {
        this.result = this.num1 + this.num2;
        return this.result;
    }

    public double subtract() {
        this.result = this.num1 - this.num2;
        return this.result;
    }

    public double multiply() {
        this.result = this.num1 * this.num2;
        return this.result;
    }

   
    public double divide() {
        if (this.num2 == 0) {
            System.err.println("Error: Division by zero is undefined!");
            this.result = 0;
            return this.result;
        }
        this.result = this.num1 / this.num2;
        return this.result;
    }

    
    public double power() {
        this.result = Math.pow(this.num1, this.num2);
        return this.result;
    }

   
    public double modulus() {
        if (this.num2 == 0) {
            System.err.println("Error: Modulus by zero is undefined!");
            this.result = 0;
            return this.result;
        }
        this.result = this.num1 % this.num2;
        return this.result;
    }

    public void displayState() {
        System.out.println("--- Calculator State ---");
        System.out.println("Num1: " + this.num1);
        System.out.println("Num2: " + this.num2);
        System.out.println("Latest Result: " + this.result);
        System.out.println();
    }
}