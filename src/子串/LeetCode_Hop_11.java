package 子串;


import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * 给你一个整数数组 nums，有一个大小为 k 的滑动窗口从数组的最左侧移动到数组的最右侧。你只可以看到在滑动窗口内的 k 个数字。滑动窗口每次只向右移动一位。
 * <p>
 * 返回滑动窗口中的最大值。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [1,3,-1,-3,5,3,6,7], k = 3</li>
 * <li><strong>输出:</strong> [3,3,5,5,6,7]</li>
 * <li><strong>解释:</strong>
 *     <ul>
 *     <li>[1 3 -1] -3 5 3 6 7 → 最大值 3</li>
 *     <li>1 [3 -1 -3] 5 3 6 7 → 最大值 3</li>
 *     <li>1 3 [-1 -3 5] 3 6 7 → 最大值 5</li>
 *     <li>1 3 -1 [-3 5 3] 6 7 → 最大值 5</li>
 *     <li>1 3 -1 -3 [5 3 6] 7 → 最大值 6</li>
 *     <li>1 3 -1 -3 5 [3 6 7] → 最大值 7</li>
 *     </ul>
 * </li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> nums = [1], k = 1</li>
 * <li><strong>输出:</strong> [1]</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>1 <= nums.length <= 10^5</li>
 * <li>-10^4 <= nums[i] <= 10^4</li>
 * <li>1 <= k <= nums.length</li>
 * </ul>
 */
public class LeetCode_Hop_11 {
    //TODO
    public int[] maxSlidingWindow1(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1]; // 窗口个数
        Deque<Integer> q = new ArrayDeque<>(); // 更快的写法见【Java 数组】

        for (int i = 0; i < n; i++) {
            // 1. 右边入
            while (!q.isEmpty() && nums[q.getLast()] <= nums[i]) {
                q.removeLast(); // 维护 q 的单调性
            }
            q.addLast(i); // 注意保存的是下标，这样下面可以判断队首是否离开窗口
            // 2. 左边出
            int left = i - k + 1; // 窗口左端点
            if (q.getFirst() < left) { // 队首离开窗口
                q.removeFirst();
            }
            // 3. 在窗口左端点处记录答案
            if (left >= 0) {
                // 由于队首到队尾单调递减，所以窗口最大值就在队首
                ans[left] = nums[q.getFirst()];
            }
        }
        return ans;
    }

    public int[] maxSlidingWindow2(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1]; // 窗口个数
        int[] q = new int[n];
        int head = 0, tail = -1;

        for (int i = 0; i < n; i++) {
            // 1. 右边入
            while (head <= tail && nums[q[tail]] <= nums[i]) {
                tail--; // 右边出队
            }
            q[++tail] = i; // 右边入队

            // 2. 左边出
            int left = i - k + 1; // 窗口左端点
            if (q[head] < left) { // 队首离开窗口
                head++;
            }

            // 3. 在窗口左端点处记录答案
            if (left >= 0) {
                // 由于队首到队尾单调递减，所以窗口最大值就在队首
                ans[left] = nums[q[head]];
            }
        }
        return ans;
    }

    static void main() {

        int[] nums = {1,3,-1,-3,5,3,6,7};
        int k = 3;
        System.out.println(Arrays.toString(new LeetCode_Hop_11().maxSlidingWindow1(nums, k)));
        System.out.println(Arrays.toString(new LeetCode_Hop_11().maxSlidingWindow2(nums, k)));
    }
}
