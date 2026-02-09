import java.io.*;
import java.util.Scanner;
 
public class problem{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int t = scn.nextInt();
        while (t-- > 0) {
            int n = scn.nextInt();
            int k = scn.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = scn.nextInt();
            }
 
            boolean isSorted = true;
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    isSorted = false;
                    break;
                }
            }
 
            if (k == 1) {
                System.out.println(isSorted ? "YES" : "NO");
            } else {
                System.out.println("YES");
            }
        }
        scn.close();
    }
}