public class BooleanOperationsPractice {
    public static void main(String[] args) {
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        boolean isLoggedIn = true, hasPermission = false;
        System.out.println("Akses admin panel: " + (isLoggedIn && hasPermission));
        System.out.println("true && true = " + (true && true));
        System.out.println("true && false = " + (true && false));
        System.out.println("false && true = " + (false && true));
        System.out.println("false && false = " + (false && false));

        boolean isWeekend = false, isHoliday = true;
        System.out.println("Hari libur: " + (isWeekend || isHoliday));
        System.out.println("true || true = " + (true || true));
        System.out.println("true || false = " + (true || false));
        System.out.println("false || true = " + (false || true));
        System.out.println("false || false = " + (false || false));

        boolean isRaining = true;
        boolean isSunny = !isRaining;
        System.out.println("isSunny = " + isSunny);
        System.out.println("!!isRaining = " + (!!isRaining));
        System.out.println("!(5 > 3) = " + (!(5 > 3)));

        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        boolean attendanceGood = true, gradesHigh = false, behaviorGood = true;
        System.out.println("Siswa outstanding: " + (attendanceGood && gradesHigh && behaviorGood));
        System.out.println("Siswa memuaskan: " + (attendanceGood && (gradesHigh || behaviorGood)));
        System.out.println("Perlu perbaikan: " + (!attendanceGood || !behaviorGood));

        System.out.println("\n=== APLIKASI PRAKTIS ===");

        boolean hasKeyCard = true, knowsPassword = false, isAuthorizedTime = true, isEmergency = false;
        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        boolean deniedAccess = !(normalAccess || emergencyAccess);
        System.out.println("Akses normal: " + normalAccess);
        System.out.println("Akses darurat: " + emergencyAccess);
        System.out.println("Akses ditolak: " + deniedAccess);

        isRaining = false;
        boolean isSnowing = true, isCloudy = true;
        int temperature = -5;
        boolean goodWeather = !isRaining && !isSnowing && temperature > 0;
        boolean needUmbrella = isRaining || (isCloudy && temperature > 20);
        boolean dangerousRoad = isSnowing || (isRaining && temperature < 5);
        System.out.println("Cuaca bagus untuk outdoor: " + goodWeather);
        System.out.println("Butuh payung: " + needUmbrella);
        System.out.println("Jalan berbahaya: " + dangerousRoad);

        System.out.println("\n=== EVALUASI SHORT-CIRCUIT ===");

        int a = 5, b = 0;
        boolean test1 = (b != 0) && (a / b > 2);
        boolean test2 = (b == 0) || (a / b > 2);
        System.out.println("Test AND short-circuit: " + test1);
        System.out.println("Test OR short-circuit: " + test2);

        boolean expensiveCheck1 = false, expensiveCheck2 = true;
        System.out.println("AND short-circuit: " + (expensiveCheck1 && expensiveCheck2));
        System.out.println("OR short-circuit: " + (expensiveCheck2 || expensiveCheck1));
    }
}
