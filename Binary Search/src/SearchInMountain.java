public class SearchInMountain {
    public static void main(String[] args) {

    }
//https://leetcode.com/problems/find-in-mountain-array/description/
    int serach(int[] arr, int target) {
        int peak = peakIndexInMountainArray(arr);
        int firstTry = orderAgnosticBS(arr,target,0, peak);
        if(firstTry != -1){
            return firstTry;
        }
        //try to search in second half
           return orderAgnosticBS(arr, target, peak + 1, arr.length - 1);
    }

    public int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length-1;

        while(start < end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid+1]) {
                //you are in decreasing order of the array
                //this may be the ans, but look in the left
                //this is why end != mid - 1
                end = mid;
            }else {
                //you are in ascending part of the array
                start = mid + 1; // because we know the mid + 1 element > mid element
            }
        }
        // in the end start == end and pointing to the largest number because of the 2 checks above
        //start and end are always trying to find the max element in above 2 checks
        //hence when they are pointing to same element, that is the maximum
        return start; // or return end as both are equal
    }

    static int orderAgnosticBS(int[] arr, int target, int start, int end)
    {
        boolean isAsc = arr[start] < arr[end];
        while(start <= end)
        {
            int mid = start + (end - start)/2;

            if(target == arr[mid])
            {
                return mid;
            }
            if(isAsc)
            {
                if(target < arr[mid])
                {
                    end = mid - 1;
                }
                else
                {
                    start = mid + 1;
                }
            }
            else
            {
                if(target > arr[mid])
                {
                    end = mid - 1;
                }
                else
                {
                    start = mid + 1;
                }
            }
        }
        return -1;
    }
}
