import java.util.Scanner;
public class ComparingIntegers {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter one integer: ");
        int num = input.nextInt();
        int numSquare = num * num;
        if(num > 100){
            System.out.printf("%d is > 100%n",num);
        }
        if(numSquare > 100){
            System.out.printf("%d is > 100%n",numSquare);
        }
        if(num < 100){
            System.out.printf("%d is < 100%n",num);
        }
        if(numSquare < 100){
            System.out.printf("%d is < 100%n",numSquare);
        }
        if(num == 100){
            System.out.printf("%d is == 100%n",num);
        }
        if(numSquare == 100){
            System.out.printf("%d is == 100%n",numSquare);
        }
        if(num != 100){
            System.out.printf("%d is != 100%n",num);
        }
        if(numSquare != 100){
            System.out.printf("%d is != 100%n",numSquare);
        }

    }

}
