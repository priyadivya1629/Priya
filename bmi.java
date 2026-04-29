class bmi {
public static void main(String[] args) {
    double weight = 70;
    double height = 175;
    double bmi = weight/(height*height)/10000;
    System.out.println("The bmi is:" + bmi);
}
}