public class BubbleSort {

    public static void main(String[] args) {

          
       int arr[] = {7,9,1,5,6,2,3};

      //Bubble Sort
      //Time complexity :: O(n^2)
       for(int i=0;i<arr.length-1;i++){

        for(int j=0;j<arr.length-i-1;j++){
          
 	   if(arr[j] > arr[j+1]){
	
		int temp= arr[j];
                arr[j]= arr[j+1];
		arr[j+1] = temp;
           }
        }
       }
      for(int a: arr){
        System.out.print(a+" ");
      }
   }
}