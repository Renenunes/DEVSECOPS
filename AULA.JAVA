public class BuggyExample {

    public static int divide(int a, int b) {

        if (b == 0) {
            throw new ArithmeticException("Divisão por zero não permitida!");
        }

        return a / b;
    }

    public static void main(String[] args) {

        try {
            int result = divide(10, 0);

            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
