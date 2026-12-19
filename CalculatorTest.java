public class CalculatorTest {

    public static void main(String[] args) {

        Calculator c = new Calculator();

        assert c.add(20, 10) == 30 : "Addition failed";
        assert c.subtract(20, 10) == 10 : "Subtraction failed";
        assert c.multiply(20, 10) == 200 : "Multiplication failed";
        assert c.divide(20, 10) == 2 : "Division failed";

        System.out.println("All calculator tests passed!");
    }
}
