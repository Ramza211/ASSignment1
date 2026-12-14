import java.util.Scanner;

public class Task7 {
    static long calls = 0;
    static long found = 0;
    static StringBuilder out = new StringBuilder();


    static void gen(String s, int open, int close, int n) {
        calls++;


        if (s.length() == 2 * n) {
            found++;
            out.append(s).append(' ');
            return;
        }


        if (open < n) {
            gen(s + "(", open + 1, close, n );
        }

        if (close < open) {
            gen(s + ")", open, close + 1, n );
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");

        if (!sc.hasNextInt()) { System.out.println("Error: n must be an integer"); return; }
        int n = sc.nextInt();
        if (n < 0) { System.out.println("Error: n must be 0 or more"); return; }
        if (n > 12) { System.out.println("Error: n is too large, too many strings to print"); return; }

        gen("", 0, 0, n);
        System.out.println(found + " strings: " + out);
        System.out.println("calls: " + calls);
    }
}

