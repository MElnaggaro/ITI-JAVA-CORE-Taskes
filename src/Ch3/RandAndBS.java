package Ch3;

import java.util.*;

public class RandAndBS {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        int[] arr = new int[1000];
        Random rand = new Random();

        for (int i = 0; i < arr.length; i++)
            arr[i] = rand.nextInt(100000);

        long startMinMax = System.nanoTime();

        int min = arr[0];
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min)
                min = arr[i];
            if (arr[i] > max)
                max = arr[i];
        }

        long endMinMax = System.nanoTime();
        long timeMinMax = endMinMax - startMinMax;

        System.out.println("Min value: " + min);
        System.out.println("Max value: " + max);
        System.out.println("Time to find min and max (ns): " + timeMinMax);

        // binary search

        Arrays.sort(arr);
        System.out.print("Enter the Target: ");
        int target = console.nextInt();

        long startSearch = System.nanoTime();
        int result = binarySearch(arr, target);
        long endSearch = System.nanoTime();
        long timeSearch = endSearch - startSearch;

        if (result != -1) {
            System.out.println("Target " + target + " found at index: " + result);
        } else {

            System.out.println("Target " + target + " not found.");
        }

        System.out.println("Time for binary search (ns): " + timeSearch);
    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return -1;
    }
}