public class ComparisonOperationsPractice {
    public static void main(String[] args) {
        System.out.println("=== PERBANDINGAN NUMERIK DASAR ===");

        int firstNum = 25, secondNum = 18;
        System.out.println("firstNum > secondNum: " + (firstNum > secondNum));
        System.out.println("firstNum < secondNum: " + (firstNum < secondNum));
        System.out.println("firstNum >= secondNum: " + (firstNum >= secondNum));
        System.out.println("firstNum <= secondNum: " + (firstNum <= secondNum));
        System.out.println("firstNum == secondNum: " + (firstNum == secondNum));
        System.out.println("firstNum != secondNum: " + (firstNum != secondNum));

        System.out.println("\n=== PERBANDINGAN FLOATING-POINT ===");

        double price1 = 19.99, price2 = 20.0;
        System.out.println("price1 < price2: " + (price1 < price2));
        System.out.println("Perbedaan kurang dari 1.0: " + (Math.abs(price1 - price2) < 1.0));
        double test1 = 0.1 + 0.2;
        double test2 = 0.3;
        System.out.println("0.1 + 0.2 == 0.3: " + (test1 == test2));
        System.out.println("0.1 + 0.2: " + test1 + ", 0.3: " + test2);

        System.out.println("\n=== PERBANDINGAN KARAKTER ===");

        char letter1 = 'A', letter2 = 'B';
        System.out.println("letter1 < letter2: " + (letter1 < letter2));
        System.out.println("'a' < 'A': " + ('a' < 'A'));
        char digit = '5';
        System.out.println("Apakah digit antara '0' dan '9': " + (digit >= '0' && digit <= '9'));

        System.out.println("\n=== PERBANDINGAN STRING ===");

        String name1 = "Java", name2 = "Java";
        System.out.println("name1 == name2: " + (name1 == name2));
        String name3 = new String("Java");
        System.out.println("name1 == name3: " + (name1 == name3));
        System.out.println("name1.equals(name3): " + name1.equals(name3));
        System.out.println("equals case-sensitive: " + name1.equals("java"));
        System.out.println("equalsIgnoreCase: " + name1.equalsIgnoreCase("java"));

        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int grade = 85, passingGrade = 60, honorRoll = 90;
        System.out.println("Apakah lulus: " + (grade >= passingGrade));
        System.out.println("Honor roll: " + (grade >= honorRoll));

        int age = 17, drivingAge = 16, votingAge = 18, drinkingAge = 21;
        System.out.println("Boleh mengemudi: " + (age >= drivingAge));
        System.out.println("Boleh memilih: " + (age >= votingAge));
        System.out.println("Boleh minum: " + (age >= drinkingAge));

        double originalPrice = 100;
        double discountThreshold = 50;
        int customerAge = 65, seniorAge = 60;
        boolean bulkDiscount = originalPrice > discountThreshold;
        boolean seniorDiscount = customerAge >= seniorAge;
        System.out.println("Bulk discount: " + bulkDiscount);
        System.out.println("Senior discount: " + seniorDiscount);
        System.out.println("Diskon akhir: " + (bulkDiscount || seniorDiscount));

        System.out.println("\n=== PENGUJIAN BATAS ===");

        int score = 100;
        System.out.println("Score dalam rentang 0-100: " + (score >= 0 && score <= 100));
        score = 0;
        System.out.println("Score 0 valid: " + (score >= 0 && score <= 100));
        score = 100;
        System.out.println("Score 100 valid: " + (score >= 0 && score <= 100));
        score = -1;
        System.out.println("Score -1 valid: " + (score >= 0 && score <= 100));
        score = 101;
        System.out.println("Score 101 valid: " + (score >= 0 && score <= 100));

        int temperature = 25;
        System.out.println("Temperature valid (-10 sampai 40): " + (temperature >= -10 && temperature <= 40));

        int height = 175, minHeight = 160, maxHeight = 200;
        System.out.println("Height valid: " + (height >= minHeight && height <= maxHeight));

        score = 85;
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
    }
}
