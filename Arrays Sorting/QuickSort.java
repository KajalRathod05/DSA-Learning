public class QuickSort{

    public static int partition(int arr[], int low, int high){

        int pivot = arr[high];
        int i = low-1;
      
        // j searches for elements smaller than the pivot.
        // i tracks the boundary of elements smaller than the pivot.
        for(int j=low; j<high; j++){
            
            if(arr[j] < pivot ){ // 4 < 8
                i++;
                int temp = arr[i];//9
                arr[i] = arr[j];//4=arr[0]
                arr[j] = temp;//9=arr[1]
            }
        }
        i++;
        int temp = arr[i];
        arr[i] = arr[high];
        arr[high] = temp;

        return  i;
    }
    
    public static void quickSort(int arr[], int low, int high){

        if(low < high){

            int piIdx = partition(arr, low, high);

            // sort left-side array
            quickSort(arr,low, piIdx-1);

            // sort right-side array
            quickSort(arr, piIdx+1,high);

        }
    }
    public static void main(String[] args) {
        
        int arr[] = {9,4,5,1,2,6,8};
        int n= arr.length;

        quickSort(arr,0,n-1);

        for(int a : arr){
           System.out.print(a+" ");
        }

    }
}