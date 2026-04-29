import java.util.Scanner;
class age{
    public static void main(String[]args)
    {
        Scanner ag = new Scanner(System.in);
        System.out.println("enter a age");
        double b = ag . nextDouble();
        if ( b>=18){
            System.out.println("eligible");
        }
        else {
            System.out.println("not eligible");
        }
    }
}