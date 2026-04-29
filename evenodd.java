import java.util.Scanner;
class evenodd{
    public static void main(String[]args)
    {
        Scanner ev = new Scanner (System.in);
        System.out.println("enter a number");
        double a = ev .nextDouble();
        if (a%2==0 ){
            System.out.println("even");
            }
            else {
                System.out.println("odd");
            }
        }
    }
