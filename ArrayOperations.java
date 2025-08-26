import java.util.Arrays;

public class ArrayOperations {

    public static void main(String[] args) {
        int[] arr = {12, 45, 3, 89, 23, 89, 2};

        // 1. Find the largest element
        int largest = findLargest(arr);
        System.out.println("Largest element: " + largest);

        // 2. Sort the array in ascending order
        int[] sortedArr = arr.clone(); // clone to preserve original array
        Arrays.sort(sortedArr);
        System.out.println("Sorted array: " + Arrays.toString(sortedArr));

        // 3. Search for an element (linear search)
        int key = 23; // example element to search
        int index = linearSearch(arr, key);
        if (index != -1) {
            System.out.println("Element " + key + " found at index: " + index);
        } else {
            System.out.println("Element " + key + " not found in the array.");
        }

        // 4. Reverse the array
        int[] reversedArr = arr.clone();
        reverseArray(reversedArr);
        System.out.println("Reversed array: " + Arrays.toString(reversedArr));

        // 5. Find the second largest number
        int secondLargest = findSecondLargest(arr);
        System.out.println("Second largest element: " + secondLargest);
    }

    // Method to find the largest element
    public static int findLargest(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    // Method for linear search
    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1; // not found
    }

    // Method to reverse an array
    public static void reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    // Method to find the second largest element
    public static int findSecondLargest(int[] arr) {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax && num != max) {
                secondMax = num;
            }
        }

        // Handle case if all elements are same or array has less than 2 distinct elements
        if (secondMax == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Array does not have a second largest element");
        }
        return secondMax;
    }
}