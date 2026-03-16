package 矩阵;

import java.util.Arrays;
/**
 * 给定一个 n × n 的二维矩阵 matrix 表示一个图像。请你将图像顺时针旋转 90 度。
 * <p>
 * 你必须在 原地 旋转图像，这意味着你需要直接修改输入的二维矩阵。请不要 使用另一个矩阵来旋转图像。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> matrix = [[1,2,3],[4,5,6],[7,8,9]]</li>
 * <li><strong>输出:</strong> [[7,4,1],[8,5,2],[9,6,3]]</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]</li>
 * <li><strong>输出:</strong> [[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>n == matrix.length == matrix[i].length</li>
 * <li>1 <= n <= 20</li>
 * <li>-1000 <= matrix[i][j] <= 1000</li>
 * </ul>
 */

public class LeetCode_Hop_20 {
    public void rotate(int[][] matrix) {
        //转置
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < i; j++) {
                int a = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = a;
            }
        }
        //每行反转
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length/2; j++) {
                int a = matrix[i][j];
                matrix[i][j] = matrix[i][matrix.length - 1 - j];
                matrix[i][matrix.length - 1 - j] = a;
            }
        }
    }

    static void main() {
        int[][] matrix = {{5,1,9,11},{2,4,8,10},{13,3,6,7},{15,14,12,16}};
        new LeetCode_Hop_20().rotate(matrix);
        System.out.println(Arrays.deepToString(matrix));
    }
}
