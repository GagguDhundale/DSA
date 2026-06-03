public class rightpyramid {
    public static void main(String[] args) {
        rightpryamid(4);
    }

    static void rightpryamid(int n){
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
