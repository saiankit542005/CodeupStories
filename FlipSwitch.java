import java.util.*;
public class FlipSwitch {
    
    // 3.Problem Statement: Flip the Switch

    public int flipSwitch(int nums[]){
        int count0 = 0,count1 = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i] == 0){
                count0+=1;
            }else{
                count1+=1;
            }
        }
        return Math.min(count0,count1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array size:");
        int n = sc.nextInt();

        int nums[] = new int[n];
        System.out.println("Enter Elements:");
        for(int i=0;i<nums.length;i++){
            nums[i] = sc.nextInt();
        }

        FlipSwitch f = new FlipSwitch(); // object
       System.out.println("minimum number of flips:"+f.flipSwitch(nums));
    }
}
