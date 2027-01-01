public class InsertionSort {

    public static void main(String[] args) {

        int arr[] = { 4, 6, 2, 1, 7 };
        //            0| 1  2  3  4

        for(int i=1;i< arr.length;i++){

            int j = i - 1;//sorted array
            int current = arr[i];
            //create space for small element insertion
            while(j >=0 && arr[j] > current){
                arr[j+1] = arr[j];
                j--;
            }
            //insert small element at right position
            arr[j+1] = current;
        }

        for(int a: arr){
            System.out.print(a+" ");
        }

    }
}
