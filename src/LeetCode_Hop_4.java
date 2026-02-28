import java.util.Arrays;

/**
 * 给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。
 * <p>
 * 请注意，必须在不复制数组的情况下原地对数组进行操作。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [0,1,0,3,12]</li>
 * <li><strong>输出:</strong> [1,3,12,0,0]</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [0]</li>
 * <li><strong>输出:</strong> [0]</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>1 <= nums.length <= 10^4</li>
 * <li>-2^31 <= nums[i] <= 2^31 - 1</li>
 * </ul>
 */
public class LeetCode_Hop_4 {
    public void moveZeroes(int[] nums) {
        if(nums.length == 1){
            System.out.println(Arrays.toString(nums));
            return;
        }
        int a=0;
        while (true){
            while (nums[a] != 0){
                a++;
                if(a == nums.length - 1) {
                    System.out.println(Arrays.toString(nums));
                    return;
                }
            }
            int b = a + 1;
            while (nums[b] == 0){
                b++;
                if(b == nums.length) {
                    System.out.println(Arrays.toString(nums));
                    return;
                }
            }
            int c = nums[a];
            nums[a] = nums[b];
            nums[b] = c;
            a++;
            if(a == nums.length - 1) {
                System.out.println(Arrays.toString(nums));
                return;
            }
        }
    }

    static void main() {
        LeetCode_Hop_4 leetCodeHop4 = new LeetCode_Hop_4();
        int[] nums = {0,1};
        leetCodeHop4.moveZeroes(nums);
    }
}
