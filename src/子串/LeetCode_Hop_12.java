package 子串;

import java.util.HashMap;
import java.util.Map;

/**
 * 给定两个字符串 s 和 t，长度分别是 m 和 n，返回 s 中的 最短窗口 子串，使得该子串包含 t 中的每一个字符（包括重复字符）。
 * <p>
 * 如果没有这样的子串，返回空字符串 ""。测试用例保证答案唯一。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> s = "ADOBECODEBANC", t = "ABC"</li>
 * <li><strong>输出:</strong> "BANC"</li>
 * <li><strong>解释:</strong> 最小覆盖子串 "BANC" 包含来自字符串 t 的 'A'、'B' 和 'C'。</li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> s = "a", t = "a"</li>
 * <li><strong>输出:</strong> "a"</li>
 * <li><strong>解释:</strong> 整个字符串 s 是最小覆盖子串。</li>
 * </ul>
 * <p>
 * <strong>示例 3:</strong>
 * <ul>
 * <li><strong>输入:</strong> s = "a", t = "aa"</li>
 * <li><strong>输出:</strong> ""</li>
 * <li><strong>解释:</strong> t 中两个字符 'a' 均应包含在 s 的子串中，因此没有符合条件的子字符串，返回空字符串。</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>m == s.length</li>
 * <li>n == t.length</li>
 * <li>1 <= m, n <= 10^5</li>
 * <li>s 和 t 由英文字母组成</li>
 * </ul>
 */
public class LeetCode_Hop_12 {
    //TODO
    public String minWindow(String s, String t) {
        if (s.length() < t.length())
            return "";
        char[] chars = s.toCharArray();
        Map<Character, Integer> hashMap = new HashMap<>();
        int types = 0;
        for (int i = 0; i < t.length(); i++) {
            Character ch = t.charAt(i);
            if (hashMap.containsKey(ch)){
                hashMap.put(ch, 1);
                types++;
            }
            else
                hashMap.put(ch, hashMap.get(ch) + 1);
        }

        int l = 0;
        while (!hashMap.containsKey(chars[l])) l++;

        for (int r = l; r < chars.length; r++) {
            if(!hashMap.containsKey(chars[r]))
                continue;
            int num = hashMap.get(chars[r]);
            hashMap.put(chars[r], num - 1);

            if(num == 1){
                types--;
                if(types == 0){

                }
            }



        }

return null;
    }

    static void main() {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        System.out.println(new LeetCode_Hop_12().minWindow(s, t));
    }
}
