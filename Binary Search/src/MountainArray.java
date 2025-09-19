public class MountainArray {
    public static void main(String[] args) {

    }
    //https://leetcode.com/problems/peak-index-in-a-mountain-array/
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
}
