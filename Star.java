import java.util.Scanner;
public class Star{
    public static void main(String[]arg){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("enter no of rows");
        for(int i=0;i<=n;i++){
          for(int j=n;j<=n;j++){
            System.out.print("*");
          }
          System.out.println();
        }
    }
}