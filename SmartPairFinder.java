import java.util.Scanner;
public class SmartPairFinder {

    //5.Problem Statement: Smart Pair Finder​
    
    public static boolean smartPairFinder(int arr[], int k) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {//j start i+1
                //compare if arr[i] + arr[j] == k return true 
                if (arr[i] + arr[j] == k) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int arr[] = {3, 5, 1, 7};
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        System.out.println(smartPairFinder(arr, k));
    }
}
