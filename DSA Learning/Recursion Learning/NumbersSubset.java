import java.util.ArrayList;

public class NumbersSubset {
    
    public static void main(String[] args) {
        
        int n=3;
        ArrayList<Integer> subset = new ArrayList<>();
        findSubsets(n, subset); 
    }

    public static void findSubsets(int n, ArrayList<Integer> subset){

        if(n==0){
            System.out.println(subset);           
            return ;
        }
        subset.add(n);
        findSubsets(n-1, subset);

        subset.remove(subset.size()-1);
        findSubsets(n-1, subset);
    }
}
