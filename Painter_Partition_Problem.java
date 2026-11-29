//Painter's Partition Problem
//Input: arr[] = [5, 10, 30, 20, 15], k = 3
// Output: 35
// Explanation: The optimal allocation of boards among 3 painters is - 
// Painter 1 -> [5, 10] → time = 15
// Painter 2 -> [30] → time = 30
// Painter 3 -> [20, 15] → time = 35
// Job will be done when all painters finish i.e. at time = max(15, 30, 35) = 35
import java.util.Scanner;

class Painter_Partition_Problem {
    public static boolean isvalid(int[] arr, int k, int max) {
        int painterno = 1;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            int time = arr[i];
            if (arr[i] > max) {
                return false;
            }
            else if ((arr[i] + sum) <= max) {
                sum += arr[i];
            }
            else {
                painterno++;
                sum = arr[i];
            }
        }
        if (painterno <= k) {
            return true;
        }
        else {
            return false;
        }
    }

    public int minTime(int[] arr, int k) {
        if (arr.length < k) {
            return -1;
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        int start = 0;
        int end = sum;
        int finalans = 0;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (isvalid(arr, k, mid)) {
                finalans = mid;
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }
        return finalans;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the array elements (board lengths/times):");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.print("Enter the number of painters (k): ");
        int k = scanner.nextInt();

        Painter_Partition_Problem sol = new Painter_Partition_Problem();
        int result = sol.minTime(arr, k);

        System.out.println("The minimum time required is: " + result);

        scanner.close();
    }
}
