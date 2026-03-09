package 普通数组;

/**
 * 给你一个未排序的整数数组 nums ，请你找出其中没有出现的最小的正整数。
 * <p>
 * 请你实现时间复杂度为 O(n) 并且只使用常数级别额外空间的解决方案。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [1,2,0]</li>
 * <li><strong>输出:</strong> 3</li>
 * <li><strong>解释:</strong> 范围 [1,2] 中的数字都在数组中。</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [3,4,-1,1]</li>
 * <li><strong>输出:</strong> 2</li>
 * <li><strong>解释:</strong> 1 在数组中，但 2 没有。</li>
 * </ul>
 * <p>
 * <strong>示例 3:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [7,8,9,11,12]</li>
 * <li><strong>输出:</strong> 1</li>
 * <li><strong>解释:</strong> 最小的正数 1 没有出现。</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>1 <= nums.length <= 10^5</li>
 * <li>-2^31 <= nums[i] <= 2^31 - 1</li>
 * </ul>
 */
public class LeetCode_Hop_17 {
    public int firstMissingPositive(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            exchange(nums, nums[i]);
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != i + 1)
                return i + 1;
        }
        return nums.length + 1;
    }

    private void exchange(int[] nums, int num) {
        while (true) {
            if (num < 1 || num > nums.length || num == nums[num - 1]) {
                return;
            }
            int k = nums[num - 1];
            nums[num - 1] = num;
            num = k;
        }
    }

    static void main() {
        int[] nums = {3,4,-1,1};
        System.out.println(new LeetCode_Hop_17().firstMissingPositive(nums));
    }
}
