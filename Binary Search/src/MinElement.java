public class MinElement {
    public static void main(String[] args) {
        int[] arr = {92,76,90,82,21,-5,43};
        System.out.println(min(arr));
    }
    //assume arr.length is not zero
    static  int min(int[] arr)
    {
        int ans = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < ans)
            {
                ans = arr[i];
            }

        }
        return ans;
    }
}
