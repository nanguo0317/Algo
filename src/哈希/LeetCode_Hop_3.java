package 哈希;

import java.util.*;

/**
 * 给定一个未排序的整数数组 nums ，找出数字连续的最长序列（不要求序列元素在原数组中连续）的长度。
 * <p>
 * 请你设计并实现时间复杂度为 O(n) 的算法解决此问题。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [100,4,200,1,3,2]</li>
 * <li><strong>输出:</strong> 4</li>
 * <li><strong>解释:</strong> 最长数字连续序列是 [1, 2, 3, 4]。它的长度为 4。</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [0,3,7,2,5,8,4,6,0,1]</li>
 * <li><strong>输出:</strong> 9</li>
 * </ul>
 * <p>
 * <strong>示例 3:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [1,0,1,2]</li>
 * <li><strong>输出:</strong> 3</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>0 <= nums.length <= 10^5</li>
 * <li>-10^9 <= nums[i] <= 10^9</li>
 * </ul>
 */
public class LeetCode_Hop_3 {
    public int longestConsecutive(int[] nums) {
        if(nums == null || nums.length == 0)
            return 0;
        int max = 1;
        Set<Integer> hashSet = new HashSet<>();
        for (int i : nums) {
            hashSet.add(i);
        }
        for (Integer i : hashSet) {
            if(!hashSet.contains(i - 1)){
                int len = 1;
                int num = i;
                while (hashSet.contains(++num)){
                    len++;
                }
                if(len > max)
                    max = len;
            }
        }
        return max;

    }

    static void main() {
        LeetCode_Hop_3 demo = new LeetCode_Hop_3();
        int[] nums = {4,0,-4,-2,2,5,2,0,-8,-8,-8,-8,-1,7,4,5,5,-4,6,6,-3};
        System.out.println(demo.longestConsecutive(nums));
    }
}
