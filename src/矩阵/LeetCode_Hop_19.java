package 矩阵;

import java.util.ArrayList;
import java.util.List;

/**
 * 给你一个 m 行 n 列的矩阵 matrix ，请按照 顺时针螺旋顺序 ，返回矩阵中的所有元素。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> matrix = [[1,2,3],[4,5,6],[7,8,9]]</li>
 * <li><strong>输出:</strong> [1,2,3,6,9,8,7,4,5]</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]</li>
 * <li><strong>输出:</strong> [1,2,3,4,8,12,11,10,9,5,6,7]</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>m == matrix.length</li>
 * <li>n == matrix[i].length</li>
 * <li>1 <= m, n <= 10</li>
 * <li>-100 <= matrix[i][j] <= 100</li>
 * </ul>
 */
public class LeetCode_Hop_19 {
    private static final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}}; // 右下左上

    public List<Integer> spiralOrder1(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int size = m * n;
        List<Integer> ans = new ArrayList<>(m * n); // 预分配空间
        int i = 0;
        int j = -1; // 从 (0, -1) 开始
        for (int di = 0; ans.size() < size; di = (di + 1) % 4) {
            for (int k = 0; k < n; k++) { // 走 n 步（注意 n 会减少）
                i += DIRS[di][0];
                j += DIRS[di][1]; // 先走一步
                ans.add(matrix[i][j]); // 再加入答案
            }
            int tmp = n;
            n = m - 1; // 减少后面的循环次数（步数）
            m = tmp;
        }
        return ans;
    }
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int l = 0, r = matrix[0].length - 1, t = 0 , d = matrix.length - 1;
        while (true){
            for (int i = l; i <= r; i++) {
                list.add(matrix[t][i]);
            }
            if(++t > d) break;

            for (int i = t; i <= d; i++) {
                list.add(matrix[i][r]);
            }
            if(--r < l) break;

            for (int i = r; i >= l; i--) {
                list.add(matrix[d][i]);
            }
            if(--d < t) break;

            for (int i = d; i >= t; i--) {
                list.add(matrix[i][l]);
            }
            if(++l > r) break;
        }
        return list;
    }

    static void main() {
        int[][] matrix = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        System.out.println(new LeetCode_Hop_19().spiralOrder(matrix));
    }
}
