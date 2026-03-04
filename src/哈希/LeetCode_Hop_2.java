package 哈希;

import java.math.BigInteger;
import java.util.*;

/**
 * 给你一个字符串数组，请你将字母异位词组合在一起。可以按任意顺序返回结果列表。
 * <p>
 * <strong>示例 1:</strong>
 * <ul>
 * <li><strong>输入:</strong> strs = ["eat", "tea", "tan", "ate", "nat", "bat"]</li>
 * <li><strong>输出:</strong> [["bat"],["nat","tan"],["ate","eat","tea"]]</li>
 * <li><strong>解释:</strong>
 *     <ul>
 *     <li>在 strs 中没有字符串可以通过重新排列来形成 "bat"。</li>
 *     <li>字符串 "nat" 和 "tan" 是字母异位词，因为它们可以重新排列以形成彼此。</li>
 *     <li>字符串 "ate"，"eat" 和 "tea" 是字母异位词，因为它们可以重新排列以形成彼此。</li>
 *     </ul>
 * </li>
 * </ul>
 * <p>
 * <strong>示例 2:</strong>
 * <ul>
 * <li><strong>输入:</strong> strs = [""]</li>
 * <li><strong>输出:</strong> [[""]]</li>
 * </ul>
 * <p>
 * <strong>示例 3:</strong>
 * <ul>
 * <li><strong>输入:</strong> strs = ["a"]</li>
 * <li><strong>输出:</strong> [["a"]]</li>
 * </ul>
 * <p>
 * <strong>提示:</strong>
 * <ul>
 * <li>1 <= strs.length <= 10^4</li>
 * <li>0 <= strs[i].length <= 100</li>
 * <li>strs[i] 仅包含小写字母</li>
 * </ul>
 */
public class LeetCode_Hop_2 {
    //额，我在tm干什么......
    public List<List<String>> groupAnagrams1(String[] strs) {
        int[] primeNumber = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101};
        Map<BigInteger, List<String>> hashMap = new HashMap<>();
        for (String str : strs) {
            BigInteger i = new BigInteger("1");
            for (char c : str.toCharArray()) {
                i = i.multiply(BigInteger.valueOf(primeNumber[c - 'a']));
            }
            if (!hashMap.containsKey(i)) {
                hashMap.put(i, new ArrayList<>());
            }
            hashMap.get(i).add(str);
        }
        return new ArrayList<>(hashMap.values());
    }

    //常规算法
    public List<List<String>> groupAnagrams2(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String key = new String(charArray);
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        LeetCode_Hop_2 demo = new LeetCode_Hop_2();
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(demo.groupAnagrams1(strs));
        System.out.println(demo.groupAnagrams2(strs));
    }
}
