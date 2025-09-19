// https://leetcode.com/problems/find-the-duplicate-number/description/
// Asked in Amazon and microsoft

import java.util.Arrays;

public class FindDuplicate {

    public static void main(String[] args) {

        int[] arr = {1,3,4,2,2};
        findDuplicate(arr);
        System.out.println(Arrays.toString(arr));

    }
    public static int findDuplicate(int[] nums) {
        int i = 0;
        while (i < nums.length) {

            if (nums[i] != i + 1) {
                int correct = nums[i] - 1;

                if (nums[i] != nums[correct]) {
                    swap(nums,i,correct);
                }else {
                    return  nums[i];
                }
            }else {
                i++;
            }
        }
        return  -1;
    }

    static void swap(int[] nums, int first, int second) {
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}
