public class OddOneOut {

  //4.Problem Statement: The Odd One Out
  
  public static int findSingleElement(int nums[]) {
    int n = nums.length;
    int xor = 0;
    for (int i = 0; i < n; i++) {
    xor = xor ^ nums[i];
  }
  return xor;
}
  public static void main(String args[]) {
    int nums[] = { 2, 3, 5, 4, 5, 3, 2 };
    System.out.println(findSingleElement(nums));
  }
}
