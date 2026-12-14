import java.util.Scanner;

public class Task2 {
    static long readCalls = 0;
    static long maxCalls = 0;


    static boolean readArray(Scanner sc, int[] arr, int i) {
        readCalls++;
        if (i == arr.length) return true;
        if (!sc.hasNextInt()) return false;
        arr[i] = sc.nextInt();
        return readArray(sc, arr, i + 1);
    }


    static int max(int[] arr, int i) {
        maxCalls++;

        if (i == arr.length - 1) {
            return arr[i];
        }
        int maxOfRest = max(arr, i + 1);
        return Math.max(arr[i], maxOfRest);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n");

        if (!sc.hasNextInt()) { System.out.println("Error: n must be an integer"); return; }
        int n = sc.nextInt();
        if (n <= 0) { System.out.println("Error: the array is empty, it has no maximum"); return; }
        if (n > 1000000) { System.out.println("Error: too many elements"); return; }

        int[] arr = new int[n];
        System.out.println(" n integers:");
        try {
            if (!readArray(sc, arr, 0)) { System.out.println("Error: expected " + n + " integers"); return; }
            int result = max(arr, 0);
            System.out.println(result + " (calls: " + maxCalls + ")");
        } catch (StackOverflowError e) {
            System.out.println("Error: the array is too long for recursion");
        }
    }
}

