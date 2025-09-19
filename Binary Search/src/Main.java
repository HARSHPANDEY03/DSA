public class Main {
    public static void main(String[] args)
    {
        int[] arr = {12,76,90,82,21,98,43};
        int target = 82;
        boolean ans = LinearSearch2(arr, target); // use int insted of boolean while using LinearSearch or LinerSearch1 functioin
        System.out.println(ans);

    }

    //This function returns the index of the element
    static int LinearSearch(int arr[], int target)
    {
        if(arr.length == 0)
        {
            return -1;
        }

        for (int i = 0; i <arr.length; i++)
        {
            int element = arr[i];
            if (element == target)
            {
                return i;
            }
        }

        return -1;

    }
    // This function will return the element
    static int LinearSearch1(int arr[], int target)
    {
        if(arr.length == 0)
        {
            System.out.println("The Array is empty");
            return Integer.MAX_VALUE;
        }

        for (int element : arr) {
            if (element == target) {
                return element;
            }
        }

        return Integer.MAX_VALUE;

    }
    static boolean LinearSearch2(int[] arr, int target)
    {
        if(arr.length == 0)
        {
            return false;
        }

        for (int i = 0; i <arr.length; i++)
        {
            int element = arr[i];
            if (element == target)
            {
                return true;
            }
        }

        return false;

    }

}


