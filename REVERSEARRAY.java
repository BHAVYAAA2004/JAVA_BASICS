import java.util.*;

public class REVERSEARRAY {
    public static void reverse(int arr[]) {
        int s = 0;
        int l = arr.length - 1;
        while (s < l) {
            int temp = arr[l];
            arr[l] = arr[s];
            arr[s] = temp;
            s++;
            l--;
        }

    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("ENTER NUMBERS:");
        n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("ENTER ELEMENTS:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("ORGINAL ARRAY:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
        reverse(arr);
        System.out.println("NEW ARRAY:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
        sc.close();
    }
}
