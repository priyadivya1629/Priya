import java.util.Scanner;
class bmi{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Input your Height");
        double h = sc.nextDouble();
        System.out.println("Input your Weight");
        double w = sc.nextDouble();
        double bmi = w/((h*h)/10000);
        System.out.println("BMI is" +bmi);
    }
}