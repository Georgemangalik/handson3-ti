public class UnaryOperatorsPractice {
    public static void main(String[] args) {
        System.out.println("=== OPERATOR INCREMENT DAN DECREMENT ===");

        int counter = 5;
        System.out.println("Pre-increment: " + (++counter));
        System.out.println("Post-increment: " + (counter++));
        counter = 5;
        System.out.println("Pre-decrement: " + (--counter));
        System.out.println("Post-decrement: " + (counter--));

        System.out.println("\n=== PERILAKU PRE vs POST INCREMENT ===");

        int a = 10, b = 10;
        int result1 = ++a;
        System.out.println("a: " + a + ", result1: " + result1);
        int result2 = b++;
        System.out.println("b: " + b + ", result2: " + result2);

        System.out.println("\n=== PERILAKU PRE vs POST DECREMENT ===");

        int x = 8, y = 8;
        System.out.println("Pre-decrement --x: " + (--x));
        System.out.println("x setelah pre-decrement: " + x);
        System.out.println("Post-decrement y--: " + (y--));
        System.out.println("y setelah post-decrement: " + y);

        System.out.println("\n=== UNARY PLUS DAN MINUS ===");

        int positive = 42;
        int negative = -positive;
        int backToPositive = -negative;
        int plusPositive = +positive;

        System.out.println("Positive: " + positive);
        System.out.println("Negative: " + negative);
        System.out.println("Back to positive: " + backToPositive);
        System.out.println("Unary plus: " + plusPositive);

        System.out.println("\n=== OPERATOR BOOLEAN NOT ===");

        boolean isReady = true;
        boolean isNotReady = !isReady;
        boolean doubleNot = !!isReady;
        int number = 7;
        boolean notZero = number != 0;

        System.out.println("isReady: " + isReady);
        System.out.println("isNotReady: " + isNotReady);
        System.out.println("!!isReady: " + doubleNot);
        System.out.println("Apakah number != 0: " + notZero);

        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int attempts = 0;
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);

        int lives = 3;
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);

        int i = 1;
        while (i <= 5) {
            System.out.println("Loop counter: " + i);
            i++;
        }

        int countdown = 3;
        while (countdown > 0) {
            System.out.println("Countdown: " + countdown);
            countdown--;
        }

        System.out.println("\n=== SKENARIO MENANTANG ===");

        int value = 5;
        int resultComplex1 = value++ + ++value;
        System.out.println("Result: " + resultComplex1 + ", value: " + value);

        value = 5;
        int resultComplex2 = --value + value--;
        System.out.println("Result: " + resultComplex2 + ", value: " + value);

        int score = 10;
        System.out.println("Math.max(++score, 12): " + Math.max(++score, 12));
        System.out.println("Score sekarang: " + score);

        score = 10;
        System.out.println("Math.max(score++, 12): " + Math.max(score++, 12));
        System.out.println("Score sekarang: " + score);
    }
}
