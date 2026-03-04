package 双指针;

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
    public void moveZeroes1(int[] nums) {
        if (nums.length == 1) {
            System.out.println(Arrays.toString(nums));
            return;
        }
        int a = 0, b = 0;
        while (true) {
            while (nums[b] == 0) {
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
            b++;
            if(b == nums.length) {
                System.out.println(Arrays.toString(nums));
                return;
            }
        }
    }
    public void moveZeroes(int[] nums) {
        if (nums == null || nums.length == 0) {
            return;
        }
        // 慢指针：记录下一个非零元素应该放置的位置
        int nonZeroIndex = 0;
        // 快指针遍历数组：将所有非零元素移动到数组前部
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[nonZeroIndex] = nums[i];
                nonZeroIndex++;
            }
        }
        // 将慢指针之后的所有位置填充为 0
        for (int i = nonZeroIndex; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

    static void main() {
        LeetCode_Hop_4 leetCodeHop4 = new LeetCode_Hop_4();
        int[] nums = {0,1,0,3,12};
        leetCodeHop4.moveZeroes(nums);
    }
}
