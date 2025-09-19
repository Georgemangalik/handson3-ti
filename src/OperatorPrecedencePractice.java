public class OperatorPrecedencePractice {
    public static void main(String[] args) {
        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

        int a = 10, b = 5, c = 2;
        System.out.println("a + b * c = " + (a + b * c));
        System.out.println("(a + b) * c = " + ((a + b) * c));
        System.out.println("a * b + c / 2 = " + (a * b + c / 2));
        System.out.println("a / b + c * 2 = " + (a / b + c * 2));

        System.out.println("\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

        int x = 15, y = 10, z = 20;
        System.out.println("x + y > z - 5 = " + (x + y > z - 5));
        System.out.println("x > y + z / 4 = " + (x > y + z / 4));
        System.out.println("(x + y) > (z - 5) && x < z = " + ((x + y) > (z - 5) && x < z));
        System.out.println("x * 2 + y > z && y < x + 5 = " + (x * 2 + y > z && y < x + 5));

        System.out.println("\n=== PRECEDENCE OPERATOR LOGIKA ===");

        boolean p = true, q = false, r = true;
        System.out.println("p && q || r = " + (p && q || r));
        System.out.println("p || q && r = " + (p || q && r));
        System.out.println("!p && q || r = " + (!p && q || r));
        System.out.println("p && (q || r) = " + (p && (q || r)));

        System.out.println("\n=== TIPE OPERATOR CAMPURAN ===");

        int num1 = 25, num2 = 15, num3 = 30;
        System.out.println("num1 > num2 + 5 && num3 / 2 < num1 = " + (num1 > num2 + 5 && num3 / 2 < num1));
        System.out.println("num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10 = " + (num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10));
        System.out.println("(num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10 = " + ((num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10));

        System.out.println("\n=== UNARY OPERATORS DAN PRECEDENCE ===");

        int value = 8;
        System.out.println("++value * 2 = " + (++value * 2));
        value = 8;
        System.out.println("value++ * 2 = " + (value++ * 2));
        value = 8;
        System.out.println("2 * ++value = " + (2 * ++value));
        value = 8;
        System.out.println("-value + 10 = " + (-value + 10));

        System.out.println("\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

        a = 5; b = 10;
        a += b * 2;
        System.out.println("a += b * 2 -> a = " + a);
        a = 5;
        a *= b + 3;
        System.out.println("a *= b + 3 -> a = " + a);
        a = (b > 5 ? b * 2 : b / 2);
        System.out.println("a = b > 5 ? b * 2 : b / 2 -> a = " + a);

        System.out.println("\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

        a = 8; b = 4; c = 2; int d = 6;
        System.out.println("a + b * c - d = " + (a + b * c - d));
        System.out.println("(a + b) * (c - d) = " + ((a + b) * (c - d)));
        System.out.println("a > b && c < d || a == b = " + (a > b && c < d || a == b));
        System.out.println("a > b && (c < d || a == b) = " + (a > b && (c < d || a == b)));
        System.out.println("((a + b) * c) / (d - 2) > (a - b) = " + (((a + b) * c) / (d - 2) > (a - b)));
    }
}
