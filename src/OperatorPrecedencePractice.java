public class OperatorPrecedencePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operator Precedence
         */

        // ===== PRECEDENCE OPERATOR ARITMATIKA =====
        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

        int a = 10, b = 5, c = 2;

        int result1 = a + b * c;
        // Prediksi: 10 + (5*2) = 20
        System.out.println("a + b * c = " + result1);

        int result2 = (a + b) * c;
        // Prediksi: (10+5)*2 = 30
        System.out.println("(a + b) * c = " + result2);

        int result3 = a * b + c / 2;
        // Urutan: (10*5) + (2/2) = 50 + 1 = 51
        System.out.println("a * b + c / 2 = " + result3);

        int result4 = a / b + c * 2;
        // Urutan: (10/5) + (2*2) = 2 + 4 = 6
        System.out.println("a / b + c * 2 = " + result4);

        // ===== PRECEDENCE PERBANDINGAN DAN ARITMATIKA =====
        System.out.println("\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

        int x = 15, y = 10, z = 20;

        boolean compare1 = x + y > z - 5;
        // Urutan: (15+10) > (20-5) → 25 > 15 → true
        System.out.println("x + y > z - 5 = " + compare1);

        boolean compare2 = x > y + z / 4;
        // Urutan: 20/4=5 → y+5=15 → x>15? → false
        System.out.println("x > y + z/4 = " + compare2);

        boolean compare3 = (x + y) > (z - 5) && x < z;
        // (25 > 15) && (15 < 20) → true && true = true
        System.out.println("(x+y) > (z-5) && x<z = " + compare3);

        boolean compare4 = x * 2 + y > z && y < x + 5;
        // (30+10 > 20) && (10 < 20) → (40>20 && true) = true
        System.out.println("x*2+y > z && y < x+5 = " + compare4);

        // ===== PRECEDENCE OPERATOR LOGIKA =====
        System.out.println("\n=== PRECEDENCE OPERATOR LOGIKA ===");

        boolean p = true, q = false, r = true;

        boolean logic1 = p && q || r;
        // Urutan: (true && false) || true = false || true = true
        System.out.println("p && q || r = " + logic1);

        boolean logic2 = p || q && r;
        // Urutan: (q && r) → false && true = false → p || false = true
        System.out.println("p || q && r = " + logic2);

        boolean logic3 = !p && q || r;
        // Urutan: !p=false → (false && false) || true = false || true = true
        System.out.println("!p && q || r = " + logic3);

        boolean logic4 = p && (q || r);
        // Urutan: (q || r) = true → p && true = true
        System.out.println("p && (q || r) = " + logic4);

        // ===== TIPE OPERATOR CAMPURAN =====
        System.out.println("\n=== TIPE OPERATOR CAMPURAN ===");

        int num1 = 25, num2 = 15, num3 = 30;

        boolean mix1 = num1 > num2 + 5 && num3 / 2 < num1;
        // num2+5=20 → 25>20=true, num3/2=15 <25=true → true&&true=true
        System.out.println("num1 > num2+5 && num3/2 < num1 = " + mix1);

        boolean mix2 = num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10;
        // num1+num2=40>30=true → langsung true (short-circuit OR)
        System.out.println("num1+num2 > 30 || num3-num1 <10 && num2>10 = " + mix2);

        boolean mix3 = (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10;
        // (40>30 true) → true && (15>10 true) = true
        System.out.println("(num1+num2>30 || num3-num1<10) && num2>10 = " + mix3);

        // ===== UNARY OPERATORS DAN PRECEDENCE =====
        System.out.println("\n=== UNARY OPERATORS DAN PRECEDENCE ===");

        int value = 8;
        int unary1 = ++value * 2; // ++value=9 → 9*2=18
        System.out.println("++value * 2 = " + unary1);

        value = 8;
        int unary2 = value++ * 2; // value++=8 → 8*2=16, lalu value=9
        System.out.println("value++ * 2 = " + unary2);

        value = 8;
        int unary3 = 2 * ++value; // ++value=9 → 2*9=18
        System.out.println("2 * ++value = " + unary3);

        value = 8;
        int unary4 = -value + 10; // -8+10=2
        System.out.println("-value + 10 = " + unary4);

        // ===== PRECEDENCE OPERATOR ASSIGNMENT =====
        System.out.println("\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

        a = 5; b = 10;
        a += b * 2; // b*2=20 → a=5+20=25
        System.out.println("a += b*2 → " + a);

        a = 5; b = 10;
        a *= b + 3; // b+3=13 → a=5*13=65
        System.out.println("a *= b+3 → " + a);

        a = b > 5 ? b * 2 : b / 2; // b=10>5 true → a=10*2=20
        System.out.println("a = b>5? b*2 : b/2 → " + a);

        // ===== TANDA KURUNG DAN OVERRIDE PRECEDENCE =====
        System.out.println("\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

        a = 8; b = 4; c = 2; int d = 6;

        int exp1 = a + b * c - d;
        // 8 + (4*2) - 6 = 8+8-6=10
        int exp2 = (a + b) * (c - d);
        // (12)*( -4) = -48
        System.out.println("a+b*c-d = " + exp1 + " vs (a+b)*(c-d) = " + exp2);

        boolean exp3 = a > b && c < d || a == b;
        // (8>4 && 2<6) || false = (true && true)||false = true
        boolean exp4 = a > b && (c < d || a == b);
        // (8>4) && (true || false) = true && true = true
        System.out.println("a>b && c<d || a==b = " + exp3);
        System.out.println("a>b && (c<d || a==b) = " + exp4);

        boolean nested = ((a + b) * c) / (d - 2) > (a - b);
        // ((12*2)/(4)) > (8-4) → (24/4)=6 > 4 → true
        System.out.println("((a+b)*c)/(d-2) > (a-b) = " + nested);
    }
}
