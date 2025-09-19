public class BinarySearch {
    public static void main(String[] args) {

        int[] arr = {-19, -11,-4,0, 2,23,25,41,86,92,99};
        int target = 86;
        int ans = binearySearch(arr, target);
        System.out.println(ans);
    }

    static int binearySearch(int[] arr, int target)
    {
        int start = 0;
        int end = arr.length - 1;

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

}

