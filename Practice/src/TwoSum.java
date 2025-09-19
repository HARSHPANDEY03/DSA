import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {

        int[] arr = {3,2,4};
        int target = 6;

        System.out.println(Arrays.toString(twoSum(arr,target)));

    }

        public static int[] twoSum(int[] nums, int target) {

            int[] arr = new int[2];

            HashMap<Integer, Integer> map = new HashMap<>();

            for(int i = 0; i<nums.length; i++){

                Integer value = map.get(target - nums[i]);

                if(value == null){
                    map.put(nums[i], i);
                }else {
                    arr[0] = i;
                    arr[1] = value;
                }
            }
            return arr;
        }
}

