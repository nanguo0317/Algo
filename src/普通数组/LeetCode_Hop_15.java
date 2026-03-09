package 普通数组;

import java.util.Arrays;
/**
 * 给定一个整数数组 nums，将数组中的元素向右轮转 k 个位置，其中 k 是非负数。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [1,2,3,4,5,6,7], k = 3</li>
 * <li><strong>输出:</strong> [5,6,7,1,2,3,4]</li>
 * <li><strong>解释:</strong>
 *     <ul>
 *     <li>向右轮转 1 步: [7,1,2,3,4,5,6]</li>
 *     <li>向右轮转 2 步: [6,7,1,2,3,4,5]</li>
 *     <li>向右轮转 3 步: [5,6,7,1,2,3,4]</li>
 *     </ul>
 * </li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [-1,-100,3,99], k = 2</li>
 * <li><strong>输出:</strong> [3,99,-1,-100]</li>
 * <li><strong>解释:</strong>
 *     <ul>
 *     <li>向右轮转 1 步: [99,-1,-100,3]</li>
 *     <li>向右轮转 2 步: [3,99,-1,-100]</li>
 *     </ul>
 * </li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>1 <= nums.length <= 10^5</li>
 * <li>-2^31 <= nums[i] <= 2^31 - 1</li>
 * <li>0 <= k <= 10^5</li>
 * </ul>
 * <p>
 * <strong>进阶:</strong>
 * <ul>
 * <li>尽可能想出更多的解决方案，至少有 三种 不同的方法可以解决这个问题。</li>
 * <li>你可以使用空间复杂度为 O(1) 的 原地 算法解决这个问题吗？</li>
 * </ul>
 */
public class LeetCode_Hop_15 {

    public void rotate(int[] nums, int k) {
        if (nums.length < 2) {
            return;
        }
        k = k % nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, k, nums.length - 1);
        reverse(nums, 0, k - 1);
    }

    private void reverse(int[] nums, int i, int j) {
        while (i < j) {
            int n = nums[i];
            nums[i++] = nums[j];
            nums[j--] = n;
        }
    }

    static void main() {
        int[] nums = {1, 2};
        new LeetCode_Hop_15().rotate(nums, 7);
        System.out.println(Arrays.toString(nums));
    }
}
