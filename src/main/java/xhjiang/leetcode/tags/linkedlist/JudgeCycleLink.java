package xhjiang.leetcode.tags.linkedlist;

import java.util.HashSet;
import java.util.Set;

/**
 * @description: 环形链表
 * 判断链表是否是环形
 * @author: xhjiang
 * @date: 2025/2/13 11:38
 *
 * 方法	作用	本题是否需要重写
 * equals()	判断两个对象是否相等	不需要
 * hashCode()	计算对象的哈希值	不需要
 * toString()	将对象转换为字符串，方便打印和调试	不需要
 * toString() 不参与 HashSet 的去重判断。
 *
 * 顺便记住一个面试常考的知识点：如果重写了 equals()，通常也必须同时重写 hashCode()，保证相等的对象具有相同的哈希值。
 * 因为 Java 中的 HashMap、HashSet 在判断两个对象是否相等时，会先利用 hashCode() 进行筛选，再通过 equals() 判断是否相等。
 * 如果只重写了 equals()，没有重写 hashCode()，就可能出现两个对象明明相等，却无法去重的情况。
 */
public class JudgeCycleLink {

    // 链表数据结构
    class ListNode {
        int val;
        ListNode next;

        // 构造函数
        ListNode(int x) {
            val = x;
            next = null;
        }


    }

    public boolean hasCycle(ListNode head) {
        // 判断是否有环，仅需要遍历一遍链表，将每个元素的引用存储到set集合中，如果出现重复的，则说明有环
        if (head == null || head.next == null) {
            return false;
        }
        // StringBuffer stringBuffer = new StringBuffer(); 线程安全的可变字符序列
        Set<ListNode> nodeSet = new HashSet<>();
        // 定义头节点，用于比较
        ListNode tmp = head;
        while (tmp.next != null) {
            if (!nodeSet.add(tmp.next)) {//如果有重复元素导致添加失败
                return true;
            }
            tmp = tmp.next;
        }
        return false;
    }

    public static void main(String[] args) {
        JudgeCycleLink execrise141 = new JudgeCycleLink();
        ListNode listNode = new JudgeCycleLink().new ListNode(1);
        listNode.next = new JudgeCycleLink().new ListNode(2);
        listNode.next.next = new JudgeCycleLink().new ListNode(3);
        listNode.next.next.next = listNode.next;
        System.out.println(execrise141.hasCycle(listNode));
    }


}
