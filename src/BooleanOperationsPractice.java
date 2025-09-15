public class BooleanOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Boolean
         */

        // ===== OPERATOR BOOLEAN DASAR =====
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        // Latihan 1: AND (&&)
        boolean isLoggedIn = true, hasPermission = false;
        boolean canAccessAdmin = isLoggedIn && hasPermission;
        System.out.println("User bisa akses admin panel? " + canAccessAdmin);

        System.out.println("true && true = " + (true && true));
        System.out.println("true && false = " + (true && false));
        System.out.println("false && true = " + (false && true));
        System.out.println("false && false = " + (false && false));

        // Latihan 2: OR (||)
        boolean isWeekend = false, isHoliday = true;
        boolean isDayOff = isWeekend || isHoliday;
        System.out.println("\nHari libur? " + isDayOff);

        System.out.println("true || true = " + (true || true));
        System.out.println("true || false = " + (true || false));
        System.out.println("false || true = " + (false || true));
        System.out.println("false || false = " + (false || false));

        // Latihan 3: NOT (!)
        boolean isRaining = true;
        boolean isSunny = !isRaining;
        System.out.println("\nSedang hujan? " + isRaining);
        System.out.println("Cerah? " + isSunny);
        System.out.println("!!isRaining = " + (!!isRaining));
        System.out.println("!(5 > 3) = " + (!(5 > 3)));

        // ===== EKSPRESI BOOLEAN GABUNGAN =====
        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        boolean attendanceGood = true, gradesHigh = false, behaviorGood = true;
        boolean isOutstanding = attendanceGood && gradesHigh && behaviorGood;
        boolean isSatisfactory = attendanceGood && (gradesHigh || behaviorGood);
        boolean needsImprovement = !attendanceGood || !behaviorGood;

        System.out.println("Siswa outstanding? " + isOutstanding);
        System.out.println("Siswa memuaskan? " + isSatisfactory);
        System.out.println("Siswa perlu perbaikan? " + needsImprovement);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 5: Sistem kontrol akses
        boolean hasKeyCard = true, knowsPassword = false, isAuthorizedTime = true, isEmergency = false;
        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        boolean deniedAccess = !(normalAccess || emergencyAccess);

        System.out.println("Akses normal? " + normalAccess);
        System.out.println("Akses darurat? " + emergencyAccess);
        System.out.println("Akses ditolak? " + deniedAccess);

        // Latihan 6: Pengambilan keputusan cuaca
        isRaining = false;
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        boolean goodWeather = !isRaining && !isSnowing && temperature > 0;
        boolean needUmbrella = isRaining || (isCloudy && temperature > 20);
        boolean dangerousRoad = isSnowing || (isRaining && temperature < 5);

        System.out.println("\nCuaca bagus untuk outdoor? " + goodWeather);
        System.out.println("Butuh payung? " + needUmbrella);
        System.out.println("Jalan berbahaya? " + dangerousRoad);

        // ===== EVALUASI SHORT-CIRCUIT =====
        System.out.println("\n=== EVALUASI SHORT-CIRCUIT ===");

        // Latihan 7
        int a = 5, b = 0;
        boolean safeCheck1 = (b != 0) && (a / b > 2);
        boolean safeCheck2 = (b == 0) || (a / b > 2);

        System.out.println("Ekspresi (b != 0 && a/b > 2): " + safeCheck1);
        System.out.println("Ekspresi (b == 0 || a/b > 2): " + safeCheck2);
        // Aman karena short-circuit:
        // - AND: jika b != 0 salah, ekspresi langsung false tanpa hitung a/b
        // - OR: jika b == 0 benar, ekspresi langsung true tanpa hitung a/b

        // Latihan 8
        boolean expensiveCheck1 = false, expensiveCheck2 = true;

        boolean resultAND = expensiveCheck1 && expensiveCheck2;
        boolean resultOR = expensiveCheck2 || expensiveCheck1;

        System.out.println("\nexpensiveCheck1 && expensiveCheck2 = " + resultAND);
        // Pada AND: karena expensiveCheck1 = false, bagian kanan tidak dievaluasi
        System.out.println("expensiveCheck2 || expensiveCheck1 = " + resultOR);
        // Pada OR: karena expensiveCheck2 = true, bagian kanan tidak dievaluasi
    }
}
