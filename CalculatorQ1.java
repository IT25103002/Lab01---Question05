public class CalculatorQ1 {
    
	static class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    int square(int a) {
        return a * a;
    }
}


    public static void main(String[] args) {

        Calculator calc = new Calculator();

        int part1 = calc.multiply(3, 4);

        int part2 = calc.multiply(5, 7);

        int sum = calc.add(part1, part2);

        int result = calc.square(sum);

        System.out.println("Result is : " + result);
    }
}