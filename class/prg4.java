import java.util.*;
public class prg4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] nums = new int[N];
        for(int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }
        int n=nums.length;
        int index = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
                nums[index++] = nums[i];
            }
        }
        while (index < n) {
            nums[index++] = 0;
        }
        System.out.println(Arrays.toString(nums));
    }
}
