import java.util.Scanner;

public class EfficientTraveler {

// 1.Problem Statement:The Efficient Traveler

  public static int farthestCity(int nums[], int initialEnergy) {
    int energy = initialEnergy;
    for (int i = 0; i < nums.length; i++) {
      energy -= nums[i];

      // if energy becomes negative
      if (energy < 0) {
        return i;
      }
    }
    // if we finish all cities
    return nums.length - 1;
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter length of arr:");
    int n = sc.nextInt();

    int arr[] = new int[n];
    System.out.println("Enter Elemnts of arr:");
    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
    }
    System.out.print("Enter initialEnergy:");
    int initialEnergy = sc.nextInt();
      System.out.println("farthest city index : " + farthestCity(arr, initialEnergy));
    }
  }

