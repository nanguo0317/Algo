package 普通数组;

import java.util.Arrays;

/**
 * 给你一个整数数组 nums，返回 数组 answer ，其中 answer[i] 等于 nums 中除了 nums[i] 之外其余各元素的乘积 。
 * <p>
 * 题目数据 保证 数组 nums之中任意元素的全部前缀元素和后缀的乘积都在  32 位 整数范围内。
 * <p>
 * 请 不要使用除法，且在 O(n) 时间复杂度内完成此题。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [1,2,3,4]</li>
 * <li><strong>输出:</strong> [24,12,8,6]</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [-1,1,0,-3,3]</li>
 * <li><strong>输出:</strong> [0,0,9,0,0]</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>2 <= nums.length <= 10^5</li>
 * <li>-30 <= nums[i] <= 30</li>
 * <li>输入 保证 数组 answer[i] 在  32 位 整数范围内</li>
 * </ul>
 * <p>
 * <strong>进阶:</strong>
 * <ul>
 * <li>你可以在 O(1) 的额外空间复杂度内完成这个题目吗？（ 出于对空间复杂度分析的目的，输出数组 不被视为 额外空间。）</li>
 * </ul>
 */
public class LeetCode_Hop_16 {
    public int[] productExceptSelf(int[] nums) {
        int[] suf = new int[nums.length]; //suf[i]表示nums[i]的后缀乘积
        suf[nums.length - 1] = 1;
        for (int i = nums.length - 2; i > -1; i--) {
            suf[i] = suf[i + 1] * nums[i + 1];
        }
        int pre = 1;
        for (int i = 1; i < nums.length; i++) {
            pre = pre * nums[i - 1];
            suf[i] = pre * suf[i];
        }
        return suf;
    }

    static void main() {
        int[] nums = {1,2,3,4,5};
        System.out.println(Arrays.toString(new LeetCode_Hop_16().productExceptSelf(nums)));
    }
}
