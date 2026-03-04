import java.util.HashMap;
import java.util.HashSet;

/**
 * 给你一个整数数组 nums 和一个整数 k ，请你统计并返回 该数组中和为 k 的子数组的个数 。
 * <p>
 * 子数组是数组中元素的连续非空序列。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [1,1,1], k = 2</li>
 * <li><strong>输出:</strong> 2</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [1,2,3], k = 3</li>
 * <li><strong>输出:</strong> 2</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>1 <= nums.length <= 2 * 10^4</li>
 * <li>-1000 <= nums[i] <= 1000</li>
 * <li>-10^7 <= k <= 10^7</li>
 * </ul>
 */
public class LeetCode_Hop_9 {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> hashMap = new HashMap<>();
        int count = 0;
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i - 1] + nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == k) {
                count++;
            }
            if(hashMap.containsKey(nums[i] - k)){
                count += hashMap.get(nums[i] - k);
            }
            if(hashMap.containsKey(nums[i]))
                hashMap.put(nums[i], hashMap.get(nums[i]) + 1);
            else
                hashMap.put(nums[i], 1);
        }
        return count;
    }

    static void main() {
        int[] nums = {1,-1,0};
        int k = 0;
        System.out.println(new LeetCode_Hop_9().subarraySum(nums, k));
    }
}
