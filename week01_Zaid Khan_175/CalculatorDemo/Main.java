public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Test 1: Power
        calc.setNumbers(2, 3);
        calc.power();
        calc.displayState();

        // Test 2: Modulus
        calc.setNumbers(10, 3);
        calc.modulus();
        calc.displayState();

        // Test 3: Edge Case (Divide by Zero)
        calc.setNumbers(10, 0);
        calc.divide();
        calc.displayState();
    }
}