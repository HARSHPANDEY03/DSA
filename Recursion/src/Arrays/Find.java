package Arrays;

import java.util.ArrayList;

public class Find {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6,7,8,7,9};
        System.out.println(find(arr,5,0));
        System.out.println(findIndex(arr, 5,0));
        ArrayList<Integer> ans = findAllIndex(arr,7,0, new ArrayList<>() );
        System.out.println(ans);
    }

    static boolean find(int[] arr, int target, int index) {
        if (index == arr.length){
            return false;
        }
        return arr[index] == target || find(arr, target, index + 1);
    }
    
    static int findIndex(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }else {
            return findIndex(arr,target,index + 1);
        }
    }
    
    static ArrayList<Integer> findAllIndex(int[] arr, int target, int index, ArrayList<Integer> list) {
        if (index == arr.length) {
            return list;
        }
        if (arr[index] == target) {
            list.add(index);
        }
        return findAllIndex(arr, target, index + 1, list);
    }
}
