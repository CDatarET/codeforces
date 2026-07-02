import java.util.Scanner;
//4 8 12
public class OptimalPurchase{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int cases = scan.nextInt();
        for(int i = 0; i < cases; i++){
            long n = scan.nextInt();
            long a = scan.nextInt();
            long b = scan.nextInt();

            if(b >= a * 3){
                System.out.println(n * a);
            }
            else{
                long alone = n % 3;
                if(alone == 0){
                    System.out.println(n / 3 * b);
                }
                else{
                    long confirm = (n / 3) * b;
                    if(b >= a * 2 || (alone == 1 && a < b)){
                        System.out.println(confirm + alone * a);
                    }
                    else{
                        System.out.println(confirm + b);
                    }
                }
            }
        }
    }
}