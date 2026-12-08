
public class ArrayPrograms {

    public static void main(String[] args) {

        int[] arr = {10, 20, 5, 30, 15};

        // Find maximum element
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Maximum element: " + max);

        // Reverse array
        System.out.print("Reverse array: ");

        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}
