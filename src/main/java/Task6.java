import java.util.Scanner;

public class Task6 {
    static long calls = 0;
    static long moves = 0;
    static long[] diskMoves;


    static void hanoi(int n, char from, char to, char via) {
        calls++;


        if (n == 0) {
            return;
        }


        hanoi(n - 1, from, via, to);


        System.out.println("disk " + n + ": " + from + " -> " + to);
        moves++;
        diskMoves[n]++;


        hanoi(n - 1, via, to, from);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");

        if (!sc.hasNextInt()) { System.out.println("Error: n must be an integer"); return; }
        int n = sc.nextInt();
        if (n < 0) { System.out.println("Error: n must be 0 or more"); return; }
        if (n > 20) { System.out.println("Error: n is too large, too many moves to print"); return; }

        diskMoves = new long[n + 1];
        hanoi(n, 'A', 'C', 'B');
        System.out.println(moves);
        System.out.println("calls: " + calls);
        if (n >= 3) System.out.println("disk 3 moved " + diskMoves[3] + " times");
    }
}

