public class InsertionSort {

  public static void main(String args[]) {

    int arr[] = { 9, 8, 2, 5, 4, 1, 6, 3 };
    // 0|1 2 3 4 5 6 7

    // Insertion Sort
    for (int i = 1; i < arr.length; i++) {

      int j = i - 1;// arr[0]=9 -> sorted array
      int current = arr[i];// arr[1]=8 -->UnSorted

      while (j >= 0 && arr[j] > current) {
        arr[j + 1] = arr[j];
        j--;
      }
      arr[j + 1] = current;
    }
    
    for (int a : arr) {
      System.out.print(" " + a + " ");
    }

  }

}
