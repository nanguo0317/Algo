package 双指针;

/**
 * 给定 n 个非负整数表示每个宽度为 1 的柱子的高度图，计算按此排列的柱子，下雨之后能接多少雨水。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> height = [0,1,0,2,1,0,1,3,2,1,2,1]</li>
 * <li><strong>输出:</strong> 6</li>
 * <li><strong>解释:</strong> 上面是由数组 [0,1,0,2,1,0,1,3,2,1,2,1] 表示的高度图，在这种情况下，可以接 6 个单位的雨水（蓝色部分表示雨水）。</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> height = [4,2,0,3,2,5]</li>
 * <li><strong>输出:</strong> 9</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>n == height.length</li>
 * <li>1 <= n <= 2 * 10^4</li>
 * <li>0 <= height[i] <= 10^5</li>
 * </ul>
 */
public class LeetCode_Hop_7 {
    public int trap(int[] height) {
        if (height.length < 3)
            return 0;
        int count = 0;
        int l = 0, r = height.length - 1;
        int lmax = l, rmax = r;

        while (l < r && height[l + 1] >= height[l]) l++;
        while (l < r && height[r - 1] >= height[r]) r--;

        while (l < r) {
            if (height[l] <= height[r]) {
                l++;
                while (l < r && height[l] <= height[lmax]) l++;
                int a = height[lmax];
                for (lmax++; lmax < l; lmax++) {
                    int diff = a - height[lmax];
                    if (diff > 0)
                        count += diff;
                }
            } else {
                r--;
                while (l < r && height[r] <= height[rmax]) r--;
                int a = height[rmax];
                for (rmax--; rmax > r; rmax--) {
                    int diff = a - height[rmax];
                    if (diff > 0)
                        count += diff;
                }
            }

        }
        return count;
    }

    static void main() {
        int[] height = {4, 2, 0, 3, 2, 5};
        System.out.println(new LeetCode_Hop_7().trap(height));
    }
}
