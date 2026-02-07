public class CalculatorQ2 {

    static class Calculator {

        int add(int a, int b) {
            return a + b;
        }

        int multiply(int a, int b) {
            return a * b;
        }

        int square(int a) {
            return multiply(a, a);
        }
    }

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        int result = calc.add(
                        calc.square(calc.add(4, 7)), 
                        calc.square(calc.add(8, 3))
                     );

        System.out.println("Result is: " + result);
    }
}
