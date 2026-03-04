package 双指针;

/**
 * 给定一个长度为 n 的整数数组 height 。有 n 条垂线，第 i 条线的两个端点是 (i, 0) 和 (i, height[i])。
 * <p>
 * 找出其中的两条线，使得它们与 x 轴共同构成的容器可以容纳最多的水。
 * <p>
 * 返回容器可以储存的最大水量。
 * <p>
 * 说明：你不能倾斜容器。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> [1,8,6,2,5,4,8,3,7]</li>
 * <li><strong>输出:</strong> 49</li>
 * <li><strong>解释:</strong> 图中垂直线代表输入数组 [1,8,6,2,5,4,8,3,7]。在此情况下，容器能够容纳水（表示为蓝色部分）的最大值为 49。</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> height = [1,1]</li>
 * <li><strong>输出:</strong> 1</li>
 * </ul>
 * <p>
 * 提示：
 *
 * <li> n == height.length</li>
 * <li>2 <= n <= 105</li>
 * <li>0 <= height[i] <= 104</li>
 */
public class LeetCode_Hop_5 {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1, max = 0;
        while (left != right) {
            int s = (right - left) * Math.min(height[left], height[right]);
            if (s > max)
                max = s;

            if (height[left] < height[right])
                left++;
            else
                right--;
        }
        return max;
    }

    static void main() {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(new LeetCode_Hop_5().maxArea(height));
    }
}
