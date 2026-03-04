import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * 给定一个字符串 s ，请你找出其中不含有重复字符的最长子串的长度。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> s = "abcabcbb"</li>
 * <li><strong>输出:</strong> 3</li>
 * <li><strong>解释:</strong> 因为无重复字符的最长子串是 "abc"，所以其长度为 3。注意 "bca" 和 "cab" 也是正确答案。</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> s = "bbbbb"</li>
 * <li><strong>输出:</strong> 1</li>
 * <li><strong>解释:</strong> 因为无重复字符的最长子串是 "b"，所以其长度为 1。</li>
 * </ul>
 * <p>
 * <strong>示例 3:</strong>
 * <ul>
 * <li><strong>输入:</strong> s = "pwwkew"</li>
 * <li><strong>输出:</strong> 3</li>
 * <li><strong>解释:</strong> 因为无重复字符的最长子串是 "wke"，所以其长度为 3。请注意，你的答案必须是 子串 的长度，"pwke" 是一个子序列，不是子串。</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>0 <= s.length <= 5 * 10^4</li>
 * <li>s 由英文字母、数字、符号和空格组成</li>
 * </ul>
 */
public class LeetCode_Hop_8 {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> hashSet = new HashSet<>();
        int right = -1, max = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (i != 0) {
                //左指针右移
                hashSet.remove(s.charAt(i - 1));
            }
            while (right < n - 1 && !hashSet.contains(s.charAt(right + 1))) {
                hashSet.add(s.charAt(right + 1));
                right++;
            }
            max = Math.max(max, right - i + 1);
        }
        return max;
    }

    static void main() {
        String s = "abcabcbb";
        System.out.println(new LeetCode_Hop_8().lengthOfLongestSubstring(s));
    }
}
