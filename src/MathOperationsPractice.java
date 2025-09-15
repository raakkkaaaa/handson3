public class MathOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Matematika
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk berlatih
         * operator aritmatika dan memahami berbagai operasi numerik.
         */

        // ===== OPERATOR ARITMATIKA DASAR =====
        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

        // Latihan 1
        int num1 = 25, num2 = 4;

        int penjumlahan = num1 + num2;
        int pengurangan = num1 - num2;
        int perkalian = num1 * num2;
        int pembagianInt = num1 / num2; // pembagian integer
        int modulus = num1 % num2;

        System.out.println("Penjumlahan: " + penjumlahan);
        System.out.println("Pengurangan: " + pengurangan);
        System.out.println("Perkalian: " + perkalian);
        System.out.println("Pembagian Integer: " + pembagianInt);
        System.out.println("Sisa Bagi (Modulus): " + modulus);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        //Latihan 2
        int hasilInt = 17 / 5;
        double hasilFloat1 = 17.0 / 5;
        double hasilFloat2 = (double) 17 / 5;

        System.out.println("Pembagian Integer 17/5: " + hasilInt);
        System.out.println("Pembagian Floating-point 17.0/5: " + hasilFloat1);
        System.out.println("Pembagian Casting (double)17/5: " + hasilFloat2);

        // ===== KALKULASI PRAKTIS =====
        System.out.println("\n=== KALKULASI PRAKTIS ===");

        double panjang = 12.5, lebar = 8.3;
        double luas = panjang * lebar;
        double keliling = 2 * (panjang + lebar);

        double hargaBarang = 15.99;
        int jumlahBarang = 3;
        double totalHarga = jumlahBarang * hargaBarang;
        double pajak = totalHarga * 0.08;
        double totalDenganPajak = totalHarga + pajak;

        double celsius = 25;
        double fahrenheit = (celsius * 9 / 5) + 32;

        int hari = 50;
        int minggu = hari / 7;
        int sisaHari = hari % 7;

        System.out.println("Luas Persegi Panjang: " + luas);
        System.out.println("Keliling Persegi Panjang: " + keliling);
        System.out.println("Total Harga (dengan pajak 8%): " + totalDenganPajak);
        System.out.println("25°C ke Fahrenheit: " + fahrenheit);
        System.out.println("50 hari = " + minggu + " minggu penuh dan " + sisaHari + " hari sisa");

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\n=== KALKULASI KOMPLEKS ===");

        double kecepatan = 65.5, waktu = 2.75;
        double jarak = kecepatan * waktu;

        double pokok = 1000, sukuBunga = 0.05;
        int tahun = 3;
        double jumlah = pokok * Math.pow((1 + sukuBunga), tahun);

        int[] nilaiUjian = {85, 92, 78, 96, 88};
        double totalNilai = 0;
        for (int nilai : nilaiUjian) {
            totalNilai += nilai;
        }
        double rataRata = totalNilai / nilaiUjian.length;

        System.out.println(String.format("Jarak Tempuh: %.2f km", jarak));
        System.out.println(String.format("Jumlah (Bunga Majemuk): %.2f", jumlah));
        System.out.println(String.format("Rata-rata Nilai Ujian: %.2f", rataRata));
    }
}
