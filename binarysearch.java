public class BinarySearch {
    public static int search(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
  while (low <= high) {
            // Using this formula prevents integer overflow for very large arrays
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid; // Target found at index 'mid'
            }

            if (arr[mid] < target) {
                low = mid + 1; // Look in the right half
            } else {
                high = mid - 1; // Look in the left half
            }
        }

        return -1; // Target not found
    }
public static void main(String[] args) {
        int[] data = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int target = 23;
        int result = search(data, target);
        
        System.out.println(result != -1 ? "Element found at index: " + result : "Not found");
    }
}
