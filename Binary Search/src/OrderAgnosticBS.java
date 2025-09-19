public class OrderAgnosticBS {
    public static void main(String[] args) {
//        int[] arr = {-19, -11,-4,0, 2,23,25,41,86,92,99};
        int[] arr = {90,89,86,78,62,32,30,21,10,4,3,1};
        int target = 86;
        int ans = orderAgnosticBS(arr, target);
        System.out.println(ans);

    }

    static int orderAgnosticBS(int[] arr, int target)
    {
        int start = 0;
        int end = arr.length - 1;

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
