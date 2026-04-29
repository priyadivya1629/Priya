import java.util.Scanner;
class marks{
    public static void main(String[] args)
    {
        Scanner ma = new Scanner (System.in);
        System.out.println ("Input your first Mark");
        double a = ma.nextDouble();
        System.out.println ("Input your second Mark");
        double b = ma.nextDouble();
         System.out.println ("Input your third Mark");
          double c = ma.nextDouble();
          double total= a+b+c;
          double average=total/3;
          System.out.println("TOTAL is" +total);
          System.out.println("AVERAGE is" +average);

            if(average>=50){
          System.out.println("pass");
          }
          else{
          System.out.println("fail");
          }
}
}
          
