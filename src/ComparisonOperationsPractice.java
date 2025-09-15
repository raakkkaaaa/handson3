public class ComparisonOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Perbandingan
         */

        // ===== PERBANDINGAN NUMERIK DASAR =====
        System.out.println("=== PERBANDINGAN NUMERIK DASAR ===");

        int firstNum = 25, secondNum = 18;
        System.out.println("firstNum > secondNum: " + (firstNum > secondNum));
        System.out.println("firstNum < secondNum: " + (firstNum < secondNum));
        System.out.println("firstNum >= secondNum: " + (firstNum >= secondNum));
        System.out.println("firstNum <= secondNum: " + (firstNum <= secondNum));
        System.out.println("firstNum == secondNum: " + (firstNum == secondNum));
        System.out.println("firstNum != secondNum: " + (firstNum != secondNum));

        // ===== PERBANDINGAN FLOATING-POINT =====
        System.out.println("\n=== PERBANDINGAN FLOATING-POINT ===");

        double price1 = 19.99, price2 = 20.0;
        System.out.println("price1 < price2: " + (price1 < price2));
        System.out.println("Perbedaan harga < 1.0: " + (Math.abs(price1 - price2) < 1.0));

        double sum = 0.1 + 0.2;
        System.out.println("0.1 + 0.2 == 0.3 ? " + (sum == 0.3));
        System.out.println("Nilai sebenarnya 0.1+0.2: " + sum);

        // ===== PERBANDINGAN KARAKTER =====
        System.out.println("\n=== PERBANDINGAN KARAKTER ===");

        char letter1 = 'A', letter2 = 'B';
        System.out.println("letter1 < letter2: " + (letter1 < letter2) + " (karena ASCII 'A' < 'B')");
        System.out.println("'a' > 'A': " + ('a' > 'A') + " (huruf kecil punya nilai ASCII lebih besar)");
        char digit = '5';
        System.out.println("digit antara '0' dan '9'? " + (digit >= '0' && digit <= '9'));

        // ===== PERBANDINGAN STRING =====
        System.out.println("\n=== PERBANDINGAN STRING ===");

        String name1 = "Java", name2 = "Java";
        System.out.println("name1 == name2: " + (name1 == name2));

        String name3 = new String("Java");
        System.out.println("name1 == name3: " + (name1 == name3));
        System.out.println("name1.equals(name3): " + name1.equals(name3));
        System.out.println("\"Java\".equals(\"java\"): " + "Java".equals("java"));
        System.out.println("\"Java\".equalsIgnoreCase(\"java\"): " + "Java".equalsIgnoreCase("java"));

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int grade = 85, passingGrade = 60, honorRoll = 90;
        System.out.println("Siswa lulus? " + (grade >= passingGrade));
        System.out.println("Siswa honor roll? " + (grade >= honorRoll));

        int age = 17, drivingAge = 16, votingAge = 18, drinkingAge = 21;
        System.out.println("Boleh mengemudi? " + (age >= drivingAge));
        System.out.println("Boleh memilih? " + (age >= votingAge));
        System.out.println("Boleh minum? " + (age >= drinkingAge));

        double originalPrice = 100;
        double discountThreshold = 50;
        int customerAge = 65, seniorAge = 60;
        boolean bulkDiscount = originalPrice > discountThreshold;
        boolean seniorDiscount = customerAge >= seniorAge;
        System.out.println("Diskon bulk? " + bulkDiscount);
        System.out.println("Diskon senior? " + seniorDiscount);
        System.out.println("Layak dapat diskon? " + (bulkDiscount || seniorDiscount));

        // ===== PENGUJIAN BATAS =====
        System.out.println("\n=== PENGUJIAN BATAS ===");

        int score = 100;
        System.out.println("Score valid (0-100)? " + (score >= 0 && score <= 100));

        int[] testScores = {0, 100, -1, 101};
        for (int s : testScores) {
            System.out.println("Score " + s + " valid? " + (s >= 0 && s <= 100));
        }

        int temp = 35;
        System.out.println("Suhu valid (-10 s.d 40)? " + (temp >= -10 && temp <= 40));

        int height = 175, minHeight = 160, maxHeight = 200;
        System.out.println("Tinggi valid? " + (height >= minHeight && height <= maxHeight));

        // Sistem penilaian
        int examScore = 85;
        String gradeLetter;
        if (examScore >= 90) {
            gradeLetter = "A";
        } else if (examScore >= 80) {
            gradeLetter = "B";
        } else if (examScore >= 70) {
            gradeLetter = "C";
        } else if (examScore >= 60) {
            gradeLetter = "D";
        } else {
            gradeLetter = "F";
        }
        System.out.println("Nilai ujian " + examScore + " = " + gradeLetter);
    }
}
