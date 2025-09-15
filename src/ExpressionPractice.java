public class ExpressionPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Expression, Statement & Block
         */

        // ===== EXPRESSIONS =====
        System.out.println("=== EXPRESSIONS ===");

        int a = 10;
        int b = 5;

        // - Arithmetic expressions
        int sum = a + b; // expression penjumlahan
        int product = a * b; // expression perkalian

        // - Boolean expression
        boolean isAGreater = a > b;

        // - String expression
        String greeting = "Hello " + "World";

        // - Method call expression
        double power = Math.pow(2, 3); // 2^3 = 8

        // Print hasil
        System.out.println("Sum (a + b) = " + sum);
        System.out.println("Product (a * b) = " + product);
        System.out.println("Is a > b? " + isAGreater);
        System.out.println("Greeting = " + greeting);
        System.out.println("Math.pow(2, 3) = " + power);

        // ===== STATEMENTS =====
        System.out.println("\n=== STATEMENTS ===");

        // - Declaration statement
        int score;

        // - Assignment statement
        score = 85;

        // - Conditional statement
        if (score >= 60) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        // - Loop statement
        for (int i = 1; i <= 3; i++) {
            System.out.println("Loop iteration: " + i);
        }

        // ===== BLOCKS =====
        System.out.println("\n=== BLOCKS ===");

        int x = 15;

        // - If block
        if (x > 10) {
            String category = "High";
            System.out.println("x = " + x + ", category = " + category);
        }

        // - For loop block
        for (int i = 1; i <= 3; i++) {
            int iteration = i; // variabel lokal hanya berlaku di block ini
            System.out.println("Iteration number: " + iteration);
        }

        // Latihan 4: Demonstrasikan variable scope
        int outerVariable = 100;

        {
            int innerVariable = 50;
            System.out.println("Outer variable (inside block) = " + outerVariable);
            System.out.println("Inner variable = " + innerVariable);
            outerVariable += 25; // memodifikasi nilai outerVariable
        }

        System.out.println("Outer variable (after block) = " + outerVariable);
        // System.out.println(innerVariable); // ERROR: innerVariable tidak bisa diakses di luar block
    }
}
