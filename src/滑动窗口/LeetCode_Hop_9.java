package 滑动窗口;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 给定两个字符串 s 和 p，找到 s 中所有 p 的 异位词 的子串，返回这些子串的起始索引。不考虑答案输出的顺序。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> s = "cbaebabacd", p = "abc"</li>
 * <li><strong>输出:</strong> [0,6]</li>
 * <li><strong>解释:</strong>
 *     <ul>
 *     <li>起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。</li>
 *     <li>起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。</li>
 *     </ul>
 * </li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> s = "abab", p = "ab"</li>
 * <li><strong>输出:</strong> [0,1,2]</li>
 * <li><strong>解释:</strong>
 *     <ul>
 *     <li>起始索引等于 0 的子串是 "ab", 它是 "ab" 的异位词。</li>
 *     <li>起始索引等于 1 的子串是 "ba", 它是 "ab" 的异位词。</li>
 *     <li>起始索引等于 2 的子串是 "ab", 它是 "ab" 的异位词。</li>
 *     </ul>
 * </li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>1 <= s.length, p.length <= 3 * 10^4</li>
 * <li>s 和 p 仅包含小写字母</li>
 * </ul>
 */
public class LeetCode_Hop_9 {
    public List<Integer> findAnagrams1(String s, String p) {
        List<Integer> result = new ArrayList<>();
        int sL = s.length(), pL = p.length();

        if (sL < pL)
            return result;

        int[] arr = new int[26]; //arr数组，表示窗口中每个字母的个数与p中的差值
        int diff = 0; //窗口和p 有几种字母不同
        int r = 0; //右指针。滑动窗口左指针为 r - pL

        for (; r < pL; r++) {
            arr[s.charAt(r) - 'a']++;
            arr[p.charAt(r) - 'a']--;
        }
        for (int i : arr) {
            if (i != 0)
                diff++;
        }
        if (diff == 0)
            result.add(0);

        for (; r < sL; r++) {
            if (arr[s.charAt(r) - 'a'] == -1)
                diff--;
            if (arr[s.charAt(r) - 'a'] == 0)
                diff++;
            arr[s.charAt(r) - 'a']++;

            if (arr[s.charAt(r - pL) - 'a'] == 1)
                diff--;
            if (arr[s.charAt(r - pL) - 'a'] == 0)
                diff++;

            if (diff == 0)
                result.add(r - pL + 1);
            arr[s.charAt(r - pL) - 'a']--;
        }
        return result;
    }

    public List<Integer> findAnagrams2(String s, String p) {
        // 统计 p 的每种字母的出现次数
        int[] cntP = new int[26];
        for (char c : p.toCharArray()) {
            cntP[c - 'a']++; // 统计 p 的字母
        }

        List<Integer> ans = new ArrayList<>();
        int[] cntS = new int[26]; // 统计 s 的长为 p.length() 的子串 t 的每种字母的出现次数
        for (int right = 0; right < s.length(); right++) {
            cntS[s.charAt(right) - 'a']++; // 右端点字母进入窗口
            int left = right - p.length() + 1;
            if (left < 0) { // 窗口长度不足 p.length()
                continue;
            }
            if (Arrays.equals(cntS, cntP)) { // t 和 p 的每种字母的出现次数都相同
                ans.add(left); // t 左端点下标加入答案
            }
            cntS[s.charAt(left) - 'a']--; // 左端点字母离开窗口
        }
        return ans;
    }

    public List<Integer> findAnagrams3(String s, String p) {
        // 统计 p 的每种字母的出现次数
        int[] cnt = new int[26];
        for (char c : p.toCharArray()) {
            cnt[c - 'a']++;
        }

        List<Integer> ans = new ArrayList<>();
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            int c = s.charAt(right) - 'a';
            cnt[c]--; // 右端点字母进入窗口
            while (cnt[c] < 0) { // 字母 c 太多了
                cnt[s.charAt(left) - 'a']++; // 左端点字母离开窗口
                left++;
            }
            if (right - left + 1 == p.length()) { // t 和 p 的每种字母的出现次数都相同（证明见上）
                ans.add(left); // t 左端点下标加入答案
            }
        }
        return ans;
    }

    static void main() {
        LeetCode_Hop_9 leetCodeHop9 = new LeetCode_Hop_9();
        String s = "cbaebabacd";
        String p = "abc";

        System.out.println(leetCodeHop9.findAnagrams1(s, p));
        System.out.println(leetCodeHop9.findAnagrams2(s, p));
        System.out.println(leetCodeHop9.findAnagrams3(s, p));

    }
}
