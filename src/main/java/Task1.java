import java.util.Scanner;

public class Task1 {

    static long calls = 0;

    static long digitSum(long n, int b) {

        calls++;
        if (n == 0) return 0;
        else return (n % b) + digitSum(n / b, b);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");

        if (!sc.hasNextLong()) { System.out.println("Error: n must be an integer"); return; }
        long n = sc.nextLong();

        System.out.print("Enter b: ");

        if (!sc.hasNextInt()) { System.out.println("Error: b must be an integer"); return; }
        int b = sc.nextInt();

        if (b < 2) { System.out.println("Error: base must be at least 2"); return; }
        n = Math.abs(n);

        long result = digitSum(n, b);
        System.out.println(result + " (calls: " + calls + ")");


    }
}












