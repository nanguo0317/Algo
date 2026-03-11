package 矩阵;

import java.util.Arrays;

/**
 * 给定一个 m x n 的矩阵，如果一个元素为 0 ，则将其所在行和列的所有元素都设为 0 。请使用 原地 算法。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> matrix = [[1,1,1],[1,0,1],[1,1,1]]</li>
 * <li><strong>输出:</strong> [[1,0,1],[0,0,0],[1,0,1]]</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]</li>
 * <li><strong>输出:</strong> [[0,0,0,0],[0,4,5,0],[0,3,1,0]]</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>m == matrix.length</li>
 * <li>n == matrix[0].length</li>
 * <li>1 <= m, n <= 200</li>
 * <li>-2^31 <= matrix[i][j] <= 2^31 - 1</li>
 * </ul>
 */
public class LeetCode_Hop_18 {
    public void setZeroes1(int[][] matrix) {
        boolean[] rows = new boolean[matrix.length], columns = new boolean[matrix[0].length];
        for (int i = 0; i < rows.length; i++) {
            for (int j = 0; j < columns.length; j++) {
                if (matrix[i][j] == 0) {
                    rows[i] = true;
                    columns[j] = true;
                }
            }
        }
        for (int i = 0; i < rows.length; i++) {
            for (int j = 0; j < columns.length; j++) {
                if (rows[i] || columns[j]) {
                    matrix[i][j] = 0;
                }
            }
        }
    }
    public void setZeroes2(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        boolean flagCol0 = false, flagRow0 = false;
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                flagCol0 = true;
            }
        }
        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0) {
                flagRow0 = true;
            }
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = matrix[0][j] = 0;
                }
            }
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }
        if (flagCol0) {
            for (int i = 0; i < m; i++) {
                matrix[i][0] = 0;
            }
        }
        if (flagRow0) {
            for (int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }
    }

    static void main() {
        int[][] matrix = {{1,1,1},{1,0,1},{1,1,1}};
//        new LeetCode_Hop_18().setZeroes1(matrix);
        new LeetCode_Hop_18().setZeroes2(matrix);
        System.out.println(Arrays.deepToString(matrix));
    }
}
