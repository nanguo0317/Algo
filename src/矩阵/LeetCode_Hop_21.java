package 矩阵;
/**
 * 编写一个高效的算法来搜索 m x n 矩阵 matrix 中的一个目标值 target 。该矩阵具有以下特性：
 * <ul>
 * <li>每行的元素从左到右升序排列。</li>
 * <li>每列的元素从上到下升序排列。</li>
 * </ul>
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 5</li>
 * <li><strong>输出:</strong> true</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 20</li>
 * <li><strong>输出:</strong> false</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>m == matrix.length</li>
 * <li>n == matrix[i].length</li>
 * <li>1 <= n, m <= 300</li>
 * <li>-10^9 <= matrix[i][j] <= 10^9</li>
 * <li>每行的所有元素从左到右升序排列</li>
 * <li>每列的所有元素从上到下升序排列</li>
 * <li>-10^9 <= target <= 10^9</li>
 * </ul>
 */
public class LeetCode_Hop_21 {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = 0,n = matrix[0].length - 1;
        while (m < matrix.length && n > -1){
            if(matrix[m][n] == target)
                return true;
            if(matrix[m][n] < target)
                m++;
            else{
                n--;
            }
        }
        return false;
    }

    static void main() {
        int[][] matrix = {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
        System.out.println(new LeetCode_Hop_21().searchMatrix(matrix, 21));
    }
}
