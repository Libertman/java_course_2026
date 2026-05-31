import java.util.Arrays;


public class Break {
    public static void main(String[] args) {

        int[] arr = {5, 2, 8, 1, 9};
        int[] arr2 = {5, 2, 8, 1, 9};
        int[] arr3 = {1, 2, 3};

        System.out.println(Arrays.toString(arr));

        Arrays.sort(arr);
        int index = Arrays.binarySearch(arr, 8);

        boolean isEqual = Arrays.equals(arr2, new int[]{5,2,8,1,9});

        int result = Arrays.compare(arr3, new int[]{1,2,4});

        int[] unsorted = {4, 1, 3, 2};
        Arrays.sort(unsorted);
    }
}