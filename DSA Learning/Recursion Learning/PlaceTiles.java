public class PlaceTiles {

    public static void main(String[] args) {
        
        int n=4, m=2;

        System.out.println(placeTilesWay(n,m));

    }

    public static int placeTilesWay(int n, int m){

        if(n==m){
            return 2;
        }
        if(n<m){
            return 1;
        }

        int horizontal = placeTilesWay(n-1, m);

        int vertical = placeTilesWay(n-m, m);

        return horizontal + vertical;
    }
}