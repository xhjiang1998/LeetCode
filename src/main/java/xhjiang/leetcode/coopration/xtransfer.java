package xhjiang.leetcode.coopration;

import java.nio.charset.Charset;
import java.util.Stack;

/**
 * @description: xtransfer
 * @author: xhjiang
 * @date: 2025/3/21 18:42
 * 给定一个字符串表达式，实现一个基本计算器，来计算并返回：3+3*2=9
 *
 * 2026/12/25 两个链表相加进位最后倒序给出结果
 *
 */
public class xtransfer {
    public static int cal(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        Stack<Integer> stack = new Stack<>();
        int result = 0;
        int num = 0;
//        char sign='+';
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            //是数字
            if (Character.isDigit(c)) {
                num = c - '0';
            }
            //是符号
            if (!Character.isDigit(c) || i == s.length() - 1) {
                if (c == '+') {
                    stack.push(num);
                } else if (c == '-') {
                    stack.push(-num);
                } else if (c == '*') {
                    stack.push(stack.pop() * num);
                } else if (c == '/') {
                    stack.push(stack.pop() / num);
                }
//                sign=c;
//                num=0;
            }
        }
        while (!stack.isEmpty()) {
            result += stack.pop();
        }
        return result;
    }


    public static int cal2(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        Stack<Integer> stack = new Stack<>();
        int result = 0;
        int num = 0;
        char sign = '+';
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            //是数字
            if (Character.isDigit(c)) {
                num = c - '0';
            }
            //是符号
            if (!Character.isDigit(c) || i == s.length() - 1) {
                if (sign == '+') {
                    stack.push(num);
                } else if (sign == '-') {
                    stack.push(-num);
                } else if (sign == '*') {
                    stack.push(stack.pop() * num);
                } else if (sign == '/') {
                    stack.push(stack.pop() / num);
                }
                sign = c;
                num = 0;
            }
        }
        while (!stack.isEmpty()) {
            result += stack.pop();
        }
        return result;
    }

    public static void main(String[] args) {
        String expression = "3+3*2";
        System.out.println(cal(expression));
        System.out.println(cal2(expression));
    }


    class TwoListSumDesc {
        class ListNode {
            int value;
            ListNode next;

            ListNode(int val) {
                this.value = val;
            }

            ListNode(int val, ListNode next) {
                this.value = val;
                this.next = next;
            }
        }
        public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
            ListNode cur = new ListNode(0);
            // 进位
            int start = 0;

            // 当两个链表都有节点时，按位相加
            while (l1 != null && l2 != null) {
                int sum = l1.value + l2.value + start;
                start = sum / 10;
                cur.next = new ListNode(sum % 10);

                cur = cur.next;
                l1 = l1.next;
                l2 = l2.next;

            }

            // 如果L1更长，L1后面的继续加上dummy
            while (l1 != null) {
                int sum = l1.value + start;
                start = sum / 10;
                cur.next = new ListNode(sum % 10);

                cur = cur.next;
                l1 = l1.next;

            }

            // 如果L2更长的话，L2后面的继续加上
            while (l2 != null) {
                int sum = l2.value + start;
                start = sum / 10;
                cur.next = new ListNode(sum % 10);

                cur = cur.next;
                l2 = l2.next;
            }

            // 都遍历完了，如果有进位的话，补一个
            if (start > 0) {
                cur.next = new ListNode(start);
            }

            return cur.next;
        }


    }


}

