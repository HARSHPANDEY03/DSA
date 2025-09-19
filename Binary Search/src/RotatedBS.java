// https://leetcode.com/problems/search-in-rotated-sorted-array/description/

public class RotatedBS {
    public static void main(String[] args) {
        int[] arr = {7,8,0,1,2,3};
//        System.out.println(findPivot(arr));
        int ans = search(arr,2);
        System.out.println(ans);
    }

    static public int search(int[] nums, int target) {
        int pivot = findPivot(nums);

        // if pivot is not found that means the array is not rotated
        if(pivot == -1)
        {
            //just apply normal binary search
            return binearySearch(nums, target, 0, nums.length-1 );
        }

        // if pivot is found you have to found 2 asc arrays
        if(nums[pivot] == target)
        {
            return pivot;
        }
        if (target >= nums[0])
        {
            return binearySearch(nums, target,0,pivot-1);
        }

        return binearySearch(nums, target, pivot+1, nums.length-1);
    }

    static int binearySearch(int[] arr, int target, int start, int end)
    {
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

        return -1;
    }

    // This will not work for duplicate values
    static int findPivot(int[] arr)
    {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end)
        {
            int mid = start + (end - start) / 2;
            // 4 cases

            if (mid < end && arr[mid] > arr[mid+1])
            {
                return mid;
            }
            if (mid > start && arr[mid] < arr[mid-1])
            {
                return mid-1;
            }
            if (arr[mid] <= arr[start])
            {
                end = mid-1;
            }else {
                start = mid+1;
            }

        }
        return -1;
    }


    static int findPivotInDuplicates(int[] arr)
    {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end)
        {
            int mid = start + (end - start) / 2;
            // 4 cases
            if (mid < end && arr[mid] > arr[mid+1])
            {
                return mid;
            }
            if (mid > start && arr[mid] < arr[mid-1])
            {
                return mid-1;
            }

            if(arr[mid] == arr[start] && arr[mid] == arr[end])
            {
                //skip the duplicates
                //what is these element in the start and end were the  pivot?
                //check if start is pivot
                if (arr[start] > arr[start +1])
                {
                    return start;
                }
                start++;

                //check whether end is pivot
                if(arr[end] > arr[end-1]) {
                    return end-1;
                }
                end--;
            }
            // left side is sorted , so pivot should be in right side
            else if(arr[start] < arr[mid] || (arr[start] == arr[mid] && arr[mid] > arr[end]))
            {
                start = mid + 1;
            }else {
                end = mid - 1;
            }
        }
        return -1;
    }
}
