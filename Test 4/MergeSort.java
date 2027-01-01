public class MergeSort{

    public static void main(String[] args) {
        
        int arr[] = {4,5,2,6,7,3};

        int n = arr.length;

        divide(arr, 0,n-1);

        for(int a: arr){
            System.out.print(a+" ");
        }
    }

    public static void divide(int arr[], int si, int ei){

        if(si >= ei){
            return;
        }
        int mid = si + (ei - si)/2;

        divide(arr, si, mid);

        divide(arr,mid+1,ei);

        conquer(arr, si, mid, ei);
    }

    public static void conquer(int arr[], int si,int mid, int ei){

        int merged[] = new int[ei-si+1];
        int Idx1 = si;
        int Idx2 = mid + 1;
        int x=0;
        while(Idx1 <= mid && Idx2 <= ei){
            if(arr[Idx1] < arr[Idx2]){
                merged[x++] = arr[Idx1++];
            }else{
                merged[x++] = arr[Idx2++];
            }
        }
        while(Idx1 <= mid){
            merged[x++] = arr[Idx1++];
        }
        while (Idx2 <= ei) {
            merged[x++] = arr[Idx2++];
        }

        for(int i=0, j=si;i<merged.length;i++,j++){
            arr[j] = merged[i];
        }

    }
}