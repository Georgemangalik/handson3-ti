public class ExpressionPractice {
    public static void main(String[] args) {
        System.out.println("=== EXPRESSIONS ===");

        int a = 10;
        int b = 5;

        int sum = a + b;
        int product = a * b;
        boolean isGreater = a > b;
        String message = "Hello" + " World";
        double power = Math.pow(2, 3);

        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);
        System.out.println("Is a > b? " + isGreater);
        System.out.println("Message: " + message);
        System.out.println("Power (2^3): " + power);

        System.out.println("\n=== STATEMENTS ===");

        int score;
        score = 85;

        if (score >= 60) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        for (int i = 1; i <= 3; i++) {
            System.out.println("Loop iteration: " + i);
        }

        System.out.println("\n=== BLOCKS ===");
    }
    }