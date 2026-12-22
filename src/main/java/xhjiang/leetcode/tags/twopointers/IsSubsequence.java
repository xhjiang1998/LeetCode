package xhjiang.leetcode.tags.twopointers;

/**
 * @description: 判断子序列
 * 子序列：子序列允许跳过中间的字符，只需要保证相对顺序一致。
 * @author: xhjiang
 * @date: 2025/2/12 09:57
 */
public class IsSubsequence {
    //判断s是否是t的子序列
    public boolean isSubsequence(String s, String t) {
        if (s.equals("")) {
            return true;
        }
        int sIndex = 0;
        int tIndex = 0;
        while (sIndex < s.length() && tIndex < t.length()) {
            //相同的话都往后挪一步
            if (t.charAt(tIndex) == s.charAt(sIndex)) {
                sIndex++;
                tIndex++;
            }
            //不同的话，t往后挪一步，s不动
            else {
                tIndex++;
            }
        }
        return sIndex < s.length() ? false : true;
    }

    public static void main(String[] args) {
        IsSubsequence ex392 = new IsSubsequence();
        System.out.println(ex392.isSubsequence("", "ahbgdc"));
    }


}
