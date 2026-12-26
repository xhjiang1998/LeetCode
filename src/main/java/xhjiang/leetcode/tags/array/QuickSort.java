package xhjiang.leetcode.tags.array;

import java.util.Arrays;

/**
 * @Title: fastsort
 * @Author: hawsonJiang
 * @Date: 2026/12/23 16:56
 * @Description 快速排序
 **/
public class QuickSort {
    public void quickSort(int nums[]) {
        quickSort(nums, 0, nums.length - 1);
    }

    public void quickSort(int nums[], int left, int right) {
        if (left >= right) {
            return;
        }
        int pivot = partition(nums, left, right);
        quickSort(nums, left, pivot - 1);
        quickSort(nums, pivot + 1, right);
    }

    public int partition(int nums[], int left, int right) {
        int pivot = left;
        while (left < right) {
            //基准值在左侧，优先移动右指针
            while (left < right && nums[right] >= nums[pivot]) {
                right--;
            }
            while (left < right && nums[pivot] >= nums[left]) {
                left++;
            }
            // 两者未相遇，需要兑换两者的值。
            if (left!=right) {
                int tmp = nums[left];
                nums[left] = nums[right];
                nums[right] = tmp;
            }
        }
        // 两者相遇了，需要将当前元素和pivot兑换
        if (left == right) {
            int tmp = nums[left];
            nums[left] = nums[pivot];
            nums[pivot] = tmp;
        }
        return left;
    }

    public static void main(String[] args) {
        int nums[] = {5, 1, 1, 2, 0, 0};
        QuickSort QuickSort = new QuickSort();
        QuickSort.quickSort(nums);
        System.out.println(Arrays.toString(nums));
    }


}
