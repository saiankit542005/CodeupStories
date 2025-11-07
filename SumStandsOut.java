
public class SumStandsOut{

  // 2.Problem Statement: The Sum That Stands Out​

  public static int findBalanceIndex(int nums[]) {
    int totalSum = 0; 
    // Calculate total Sum
    for (int i = 0; i < nums.length; i++) {
      totalSum += nums[i];
    }

    int prefix = 0; // initial value of right part
    for (int j = 0; j < nums.length; j++) {
      // left part
      int suffix = totalSum - prefix - nums[j];

      // Check if prefix = suffix then return current index
      if (prefix == suffix) {
        return j;
      }
      prefix += nums[j];
    }
    return -1;
  }

  public static void main(String args[]) {
   int arr[] = {2, 3, -1, 8, 4};
      System.out.println(findBalanceIndex(arr));
    }
  }
