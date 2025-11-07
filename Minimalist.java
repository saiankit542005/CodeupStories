import java.util.*;

public class Minimalist {

    //6. Problem Statement: The Minimalist Painter
    
    public int minimalistFinder(int arr[]) {
        int larg = 0, sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i]; // find totalSum
            if (larg < arr[i]) {
                larg = arr[i]; // Largest element of array
            }
        }
        int min_total_time = sum - larg;
        return min_total_time;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of wals : ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter time for each wall:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Minimalist m = new Minimalist();
        System.out.println("minimum total time:"+m.minimalistFinder(arr));
    }   
}
