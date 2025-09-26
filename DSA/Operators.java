import java.util.Scanner;
public class Operators {
    public static void main(String[] args) {
        char c='A';
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter n:");
        int n=sc.nextInt();
        for (int i = 0; i <n; i++) {
            for(int j=0;j<=i;j++){
                System.out.print(c++);
            }
            System.out.println();
        }
    }
}
