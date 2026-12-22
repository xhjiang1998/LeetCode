package xhjiang.leetcode.tags.twopointers;

import java.util.*;

/**
 * @description: 三数之和，题目中给了两个解法，分别是
 * 先快速排序+双指针：先快排，然后for循环，定死一个值，双指针往这个值近逼
 * hashSet表：不快排，两层for循环，第一层定死一个hashSet和一个元素，两数之和等于这个元素，然后进行二层for循环
 *
 * @author: xhjiang
 * @date: 2025/2/12 10:10
 */
public class ThreeSum {
    //从整数数组中找出三个不同的下标的数，使得加起来为0，返回二维数组
    public List<List<Integer>> threeSum(int[] nums) {
        //思路：固定一个数，用双指针去找其他两数之和是否为该数负值即可
        List<List<Integer>> sumList = new ArrayList<>();
        //先快排，变有序
        quickSort(nums, 0, nums.length - 1);
        // 固定的就是i元素的对应数
        for (int i = 0; i < nums.length; i++) {
            // 跳过重复的值(因为此处已经有序了，所以只需要判断和下一个是否相同，相同的话，三数之和为0，那么第三个值肯定也是一样的
            // 直接下一次循环)
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            // i固定，然后快排，从i的左右逼近
            checkAdd(nums, i, sumList);
        }
        return sumList;
    }

    // 双指针，这里必须要先对数组进行排序，才能用双指针进行比较
    private void checkAdd(int[] nums, int i, List<List<Integer>> sumList) {
        //由于数组有序+已固定一个数nums[i]，那么其他两个数就是left和right，所以left和right的初始值分别为i+1和nums.length-1
        int left = i + 1;   //这里left可以为0，但是i从0开始，所以left从i+1开始
        int right = nums.length - 1;

        while (left < right) {
            int sum = nums[i] + nums[left] + nums[right];

            if (sum == 0) {
                // 找到一个三元组
                sumList.add(Arrays.asList(nums[i], nums[left], nums[right]));

                // 跳过重复的值
                while (left < right && nums[left] == nums[left + 1]) {
                    left++;
                }
                while (left < right && nums[right] == nums[right - 1]) {
                    right--;
                }

                // 移动指针
                left++;
                right--;
            } else if (sum < 0) {
                // 如果和小于0，移动左指针
                left++;
            } else {
                // 如果和大于0，移动右指针
                right--;
            }
        }
    }

    public void quickSort(int[] nums, int left, int right) {
        if (left < right) {
            // 1. 确定一个基准值的最终位置
            int pivotIndex = partition(nums, left, right);
            // 2. 对基准值左边的元素继续快排
            quickSort(nums, left, pivotIndex - 1);
            // 3. 对基准值右边的元素继续快排
            quickSort(nums, pivotIndex + 1, right);
        }
    }

    // 快速排序的比较和交换
    private int partition(int[] nums, int left, int right) {
        int pivot = nums[left];
        int i = left;
        int j = right;
        // 两个指针没有相遇，则继续寻找
        while (i < j) {
            // 从右往左，寻找小于基准值的元素
            while (i < j && nums[j] >= pivot) {
                j--;
            }
            // 从左往右，寻找大于基准值的元素
            while (i < j && nums[i] <= pivot) {
                i++;
            }
            // 将两个放错位置的元素交换
            if (i < j) {
                swap(nums, i, j);
            }
        }
        // 两个指针相遇，将基准值放到最终位置
        swap(nums, left, i);
        // 返回基准值的下标
        return i;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }


    public static void main(String[] args) {
        ThreeSum demo = new ThreeSum();
        int[] nums = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> lists = demo.threeSum(nums);
        List<List<Integer>> hashSet = demo.hashTable(nums);
        System.out.println(lists);
        System.out.println(hashSet);
    }

    /**
     *  哈希表解法
     *  a+b+c = 0
     *  a+b = -c
      */

    private List<List<Integer>> hashTable(int nums[]){
        Set<List<Integer>> result = new HashSet<>();
        for (int i =0;i < nums.length -2 ;i++){
            // 初始化hashSet，每轮一个定死的i，一个新的hashset
            HashSet<Integer> hashSet = new HashSet<>();
            // 转为求两数之和
            int target = -nums[i];
            for (int j = i+1; j < nums.length; j++) {
                // 计算需要补全的第三个数的值
                int implement = target - nums[j];
                // 判断第三个数是否出现过
                if (hashSet.contains(implement)){
                    List<Integer> res = Arrays.asList(
                            nums[i],nums[j],implement
                    );
                    // 先对List内部元素排序，然后放进Set，不然Set里会重复
                    Collections.sort(res);
                    result.add(res);
                }
                // 没有出现过，正常把j元素值放进set
                hashSet.add(nums[j]);
            }
        }
        return new ArrayList<>(result);
    }
}
