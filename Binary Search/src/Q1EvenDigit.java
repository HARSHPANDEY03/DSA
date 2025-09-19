

public class Q1EvenDigit {
    public static void main(String[] args) {
        int[] nums ={12,345,2,6,7896,22};
        System.out.println(findNumber(nums));
//        System.out.println(digits(565656));
    }
    static int findNumber(int[] nums)
    {
        int count = 0;
        for (int num : nums)
        {
            if (even(num))
            {
                count++;
            }
        }

        return count;
    }

    //function to check whether a number contains a even digit or not
    static boolean even(int num) {
        int numofDigit = digits(num);
        return numofDigit % 2 == 0;
    }
    //counts number of digit in a number
    static int digits(int num)
    {

        if (num < 0)
        {
            num = num * -1;
        }

        if (num == 0)
        {
            return 1;
        }

        int count = 0;
        while (num > 0)
        {
            count++;
            num = num/10;
        }

        return count;
    }
}
