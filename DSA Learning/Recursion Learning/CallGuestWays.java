public class CallGuestWays {
    
    public static void main(String[] args) {
        
        int n = 4;

        System.out.println(callGuests(n));
    }

    public  static  int callGuests(int n){

        //base case
        if(n<=1){
            return  1;
        }
        //single guest
        int singleWay = callGuests(n-1);

        //pair Guest
        int pairWay = (n-1) * callGuests(n-2);

        return  singleWay + pairWay ;

    }
}
