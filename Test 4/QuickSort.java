import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        
        int arr[] = {4,5,2,1,7};

        int n=arr.length;

        quickSort(arr, 0, n-1);

        for(int a : arr){
            System.out.print(a+" ");
        }
    }

    public static  void quickSort(int arr[], int low, int high){

        //System.out.println("call "+low+" "+high);
        if(low < high){
            
            int pIdx = partition(arr, low, high);
            
            quickSort(arr, low, pIdx-1);

            quickSort(arr, pIdx+1, high);
        }
    }

    public static int partition(int arr[], int low, int high){

        int pivot = arr[high];
        int i= low-1;//-1

        for(int j=low; j < high;j++){

            if(arr[j] < pivot){
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        i++;
        int temp  = arr[i];
        arr[i] = arr[high];
        arr[high] = temp;

        //System.out.println(Arrays.toString(arr));
        return i;
    }
}
