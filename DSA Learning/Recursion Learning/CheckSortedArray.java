public class CheckSortedArray {
    
    public static void main(String[] args) {
        
        int arr[] = {1,2,3,4,4,5};

        System.out.println(isSortedArray(arr, 0));

    }

    public static  boolean isSortedArray(int arr[], int index){

        if(index == arr.length-1){
            
            return true;
        }
        
        if(arr[index] < arr[index + 1]){  

            return isSortedArray(arr, index + 1);

        }else{
            return false;
        }
        
    }
}
