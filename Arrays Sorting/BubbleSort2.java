public class BubbleSort2 {

  public static void main(String args[]) {

    int arr[] = { 6, 7, 9, 2, 1,0, 4, 5, 8 ,1};

    for(int i = 0; i < arr.length - 1; i++){

       for(int j = 0; j < arr.length - 1 - i; j++){

        if(arr[j] > arr[j+1]){
           int temp = arr[j];
           arr[j] = arr[j+1];
           arr[j+1] = temp;
        }
       }
    }
    for(int a : arr){
      System.out.print(a+" ");
    }

  }
}