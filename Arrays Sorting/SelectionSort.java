public class SelectionSort {

  public static void main(String args[]) {

    int arr[] = { 8, 9, 2, 5, 1, 9, 3, 6 };

    // Selection Sort
    // Time complexity :: O(n^2)
    for (int i = 0; i < arr.length - 1; i++) {

      int minIndex = i;
      for (int j = i + 1; j < arr.length; j++) {

        if (arr[minIndex] > arr[j]) {
          minIndex = j;
        }
      }
      int temp = arr[minIndex];
      arr[minIndex] = arr[i];
      arr[i] = temp;

    }
    for (int a : arr) {
      System.out.print(a + " ");
    }

  }
}