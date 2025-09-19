public class Ceiling {
    public static void main(String[] args) {

        int[] arr = {2,3,5,9,14,16,18};
        int target = 15;
        int ans = ceilingOfNum(arr, target);
        System.out.println(ans);
    }
    // returns index of : smallest number >= target
    static int ceilingOfNum(int[] arr, int target)
    {
        int start = 0;
        int end = arr.length - 1;

        // but what if the target element is greater than the greatest number in the array
        if (target > arr[end])
        {
            return -1;
        }

        while(start <= end)
        {
//            int mid = (start + end)/2;   might be possible that (start + end) exceed the max val of int in java.
            int mid = start + (end - start)/2 ;

            if(target < arr[mid])
            {
                end = mid - 1;
            }
            else if (target > arr[mid])
            {
                start = mid + 1;
            }
            else
            {
                //Ans found
                return mid;
            }
        }

        return start;
    }
}
