package xhjiang.leetcode.tags.array;


/**
 * @Title: topK
 * @Author: hawsonJiang
 * @Date: 2026/12/23 13:40
 * @Description 数组中第K个最大的元素
 **/
public class TopK {
    public int findTopKElement(int nums[], int k) {
        int length = nums.length;
        int i = 0;
        // 冒泡K轮，把最大的K个数推到
        for (; i < k; i++) {
            for (int j = 0; j < length - i - 1; j++) {
                // 先排序并换位
                if (nums[j] > nums[j + 1]) {
                    int tmp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = tmp;
                }
            }
        }
        return nums[i-1];
    }

    public static void main(String[] args) {
        int nums[]={3,2,3,1,2,4,5,5,6};
        TopK topK=new TopK();
        System.out.println(topK.findTopKElement(nums,4));
    }

}
