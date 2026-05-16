import java.util.Arrays;
import java.util.Scanner;

public class RepetePlaylistTwice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] playlist = new int[n];

        for (int i = 0; i<n ; i++){
            playlist[i] = sc.nextInt();
        }
        int[] res = new int[2*n];

        for (int i = 0; i<res.length; i++){
            res[i] = playlist[i%n];
        }
        System.out.println(Arrays.toString(res));
    }
}
