import java.util.Scanner;

public class Task3 {
    static long linearCalls = 0;
    static long fastCalls = 0;


    static long powLinear(long a, long n, long m) {
        linearCalls++;

        if (n == 0) {
            return 1 % m;
        }

        return (powLinear(a, n - 1, m) * (a % m)) % m;
    }

    // a^n mod m по формуле a^n = (a^(n/2))^2, и ещё * a, если n нечётное.
    static long powFast(long a, long n, long m) {
        fastCalls++;

        if (n == 0) {
            return 1 % m;
        }


        long half = powFast(a, n / 2, m);


        long result = (half * half) % m;


        if (n % 2 == 1) {
            result = (result * (a % m)) % m;
        }


        return result;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a, n, m: ");

        if (!sc.hasNextLong()) { System.out.println("Error: a must be an integer"); return; }
        long a = sc.nextLong();
        if (!sc.hasNextLong()) { System.out.println("Error: n must be an integer"); return; }
        long n = sc.nextLong();
        if (!sc.hasNextLong()) { System.out.println("Error: m must be an integer"); return; }
        long m = sc.nextLong();

        if (n < 0) { System.out.println("Error: n must be 0 or more"); return; }
        if (m <= 0) { System.out.println("Error: m must be more than 0"); return; }
        if (m > 3000000000L) { System.out.println("Error: m is too large, long would overflow"); return; }
        a = (a % m + m) % m;       // теперь 0 <= a < m, даже если a было отрицательным

        long fast = powFast(a, n, m);
        System.out.println("fast:   " + fast + " (calls: " + fastCalls + ")");

        try {
            long linear = powLinear(a, n, m);
            System.out.println("linear: " + linear + " (calls: " + linearCalls + ")");
        } catch (StackOverflowError e) {
            System.out.println("linear: StackOverflowError after " + linearCalls + " calls, the recursion is too deep");
        }
    }
}
