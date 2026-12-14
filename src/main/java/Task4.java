import java.util.Scanner;

public class Task4 {
    static long calls = 0;     // счётчик вызовов G

    // G(0) = p, G(1) = q, G(n) = G(n-1) + G(n-2).
    static long G(int n, long p, long q) {
        calls++;


        if (n == 0) {
            return p;
        }


        if (n == 1) {
            return q;
        }


        return G(n - 1, p, q) + G(n - 2, p, q);
    }




    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter p, q, n: ");

        if (!sc.hasNextLong()) { System.out.println("Error: p must be an integer"); return; }
        long p = sc.nextLong();
        if (!sc.hasNextLong()) { System.out.println("Error: q must be an integer"); return; }
        long q = sc.nextLong();
        if (!sc.hasNextInt()) { System.out.println("Error: n must be an integer"); return; }
        int n = sc.nextInt();

        if (n < 0) { System.out.println("Error: n must be 0 or more"); return; }
        if (n > 45) { System.out.println("Error: n is too large, this would take too long"); return; }

        long result = G(n, p, q);
        System.out.println(result + " (calls: " + calls + ")");
    }
}

