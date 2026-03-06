package 普通数组;

import 子串.LeetCode_Hop_11;

/**
 * 给你一个整数数组 nums ，请你找出一个具有最大和的连续子数组（子数组最少包含一个元素），返回其最大和。
 * <p>
 * 子数组是数组中的一个连续部分。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [-2,1,-3,4,-1,2,1,-5,4]</li>
 * <li><strong>输出:</strong> 6</li>
 * <li><strong>解释:</strong> 连续子数组 [4,-1,2,1] 的和最大，为 6 。</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [1]</li>
 * <li><strong>输出:</strong> 1</li>
 * </ul>
 * <p>
 * <strong>示例 3:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [5,4,-1,7,8]</li>
 * <li><strong>输出:</strong> 23</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>1 <= nums.length <= 10^5</li>
 * <li>-10^4 <= nums[i] <= 10^4</li>
 * </ul>
 */
public class LeetCode_Hop_13 {
    public int maxSubArray(int[] nums) {
        int prefixSum = 0;
        int minPrefixSum = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            max = Math.max(max, prefixSum - minPrefixSum);
            minPrefixSum = Math.min(minPrefixSum, prefixSum);
        }
        return max;
    }

    static void main() {
        int[] nums = {-1};
        System.out.println(new LeetCode_Hop_13().maxSubArray(nums));
    }
}
