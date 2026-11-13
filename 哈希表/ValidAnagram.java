// 242. 有效的字母异位词
// 给定两个字符串 s 和 t，编写一个函数来判断 t 是否是 s 的字母异位词。
// 字母异位词：由相同字母重新排列形成的字符串（包括相同的字符串），每个字母出现的次数都相同。
//
// 示例 1：s = "anagram", t = "nagaram"  输出 true
// 示例 2：s = "rat",     t = "car"      输出 false
//
// 提示：
//   1 <= s.length, t.length <= 5 * 10^4
//   s 和 t 仅包含小写字母
// 进阶：如果输入字符串包含 unicode 字符怎么办？你能否调整你的解法来应对这种情况？
public class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        // TODO: 判断 t 是否是 s 的字母异位词
        return false;
    }

    public static void main(String[] args) {
        ValidAnagram solution = new ValidAnagram();

        System.out.println("测试1 期望=true,  实际=" + solution.isAnagram("anagram", "nagaram"));
        System.out.println("测试2 期望=false, 实际=" + solution.isAnagram("rat", "car"));
        System.out.println("测试3 期望=true,  实际=" + solution.isAnagram("a", "a"));
        System.out.println("测试4 期望=false, 实际=" + solution.isAnagram("ab", "a"));      // 长度不同
        System.out.println("测试5 期望=false, 实际=" + solution.isAnagram("aacc", "ccac")); // 长度相同但次数不同
    }
}
