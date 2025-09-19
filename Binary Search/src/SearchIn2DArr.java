import java.util.*;

public class SearchIn2DArr {
    public static void main(String[] args) {
        int[][] arr = {
                {15,21,99,32},
                {25,87,66},
                {53,90,42,68,18}

        };
        int target = 42;
        int[] ans = search(arr, target); //format of return value{row,col}
        System.out.println(Arrays.toString(ans));
        int ans2 = max(arr);
        System.out.println(ans2);
    }
    static int[] search(int[][] arr, int target){

        for (int row = 0; row < arr.length; row++)
        {
            for (int col = 0; col<arr[row].length; col++)
            {
                if (arr[row][col] == target)
                {
                    return new int[]{row,col};
                }
            }
        }
        return new int[] {-1,-1};

    }
    static int max(int[][] arr){

        int max = Integer.MIN_VALUE;

        for (int[] i : arr) {
            for (int element : i) {
                if (element > max) {
                    max = element;
                }
            }
        }
        return max;

    }
}