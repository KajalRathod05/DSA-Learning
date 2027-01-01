public class QuickSort1 {

    public static int partition(int arr[], int low, int high){

        int pivot = arr[high];
        int i= low-1;
        for(int j=low;j<high;j++){//j controlled by loop
            if(arr[j]<pivot){
                i++;//controlled by operator
                int temp = arr[j];//
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        //swap pivot at right position
        i++;
        int temp = arr[i];
        arr[i] = arr[high];
        arr[high] = temp;

        return i;
    }
    public static void quickSort(int arr[], int low, int high){

        if(low<high){

           int  piIdx = partition(arr, low, high);

          //sort left-side array
          quickSort(arr, low, piIdx-1);

          // sort right-side array
          quickSort(arr, piIdx + 1, high);

        }
    }
    public static void main(String[] args) {
        
        int arr[] = {7,6,4,3,1,2,9,0,8}; //0 1 2 3 4 6 7 8 9

        quickSort(arr, 0, arr.length-1);

        for(int a : arr){
            System.out.print(a+" ");
        }
    }
    
}
