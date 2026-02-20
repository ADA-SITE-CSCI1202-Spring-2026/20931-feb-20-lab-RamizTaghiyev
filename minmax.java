import java.util.Scanner;

public class minmax {

    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++)
            if (arr[i] < min) min = arr[i];
        return min;
    }

    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++)
            if (arr[i] > max) max = arr[i];
        return max;
    }

    public static int[] findMinMax(int[] arr) {
        int min = arr[0], max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
            if (arr[i] > max) max = arr[i];
        }
        return new int[]{min, max};
    }

    public static void main(String[] args) {

        if (args.length > 0) {
            int[] arr = new int[args.length];
            for (int i = 0; i < args.length; i++)
                arr[i] = Integer.parseInt(args[i]);

            int[] res = findMinMax(arr);
            System.out.println("min: " + res[0] + " max: " + res[1]);
            return;
        }

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        int[] res = findMinMax(arr);
        System.out.println("min: " + res[0] + " max: " + res[1]);

        sc.close();
    }
}