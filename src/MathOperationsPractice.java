public class MathOperationsPractice {
    public static void main(String[] args) {
        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

        int num1 = 25, num2 = 4;
        int sum = num1 + num2;
        int difference = num1 - num2;
        int product = num1 * num2;
        int quotient = num1 / num2;
        int remainder = num1 % num2;

        System.out.println("Penjumlahan: " + sum);
        System.out.println("Pengurangan: " + difference);
        System.out.println("Perkalian: " + product);
        System.out.println("Pembagian (integer): " + quotient);
        System.out.println("Sisa bagi: " + remainder);

        System.out.println("\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        int intDiv = 17 / 5;
        double floatDiv1 = 17.0 / 5;
        double floatDiv2 = (double) 17 / 5;

        System.out.println("Pembagian integer 17/5: " + intDiv);
        System.out.println("Pembagian floating-point 17.0/5: " + floatDiv1);
        System.out.println("Pembagian casting (double)17/5: " + floatDiv2);

        System.out.println("\n=== KALKULASI PRAKTIS ===");

        double panjang = 12.5, lebar = 8.3;
        double luas = panjang * lebar;
        double keliling = 2 * (panjang + lebar);
        double totalHarga = 3 * 15.99 * 1.08;
        double celsius = 25, fahrenheit = (celsius * 9 / 5) + 32;
        int hari = 50, minggu = hari / 7, sisaHari = hari % 7;

        System.out.println("Luas persegi panjang: " + luas);
        System.out.println("Keliling persegi panjang: " + keliling);
        System.out.println("Total harga dengan pajak: " + totalHarga);
        System.out.println("25C dalam Fahrenheit: " + fahrenheit);
        System.out.println("50 hari = " + minggu + " minggu penuh dan " + sisaHari + " hari");

        System.out.println("\n=== KALKULASI KOMPLEKS ===");

        double kecepatan = 65.5, waktu = 2.75;
        double jarak = kecepatan * waktu;
        double pokok = 1000, sukuBunga = 0.05, tahun = 3;
        double jumlah = pokok * Math.pow((1 + sukuBunga), tahun);
        double rataRata = (85 + 92 + 78 + 96 + 88) / 5.0;

        System.out.println(String.format("Jarak: %.2f km", jarak));
        System.out.println(String.format("Jumlah dengan bunga majemuk: %.2f", jumlah));
        System.out.println(String.format("Rata-rata nilai ujian: %.2f", rataRata));
    }
}
