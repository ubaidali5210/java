package practice;

public class typecasting {
    
    public static void main(String[] args){

        //implicit typecasting
        double price = 100.00;
        double finalPrice = price + 18.00;
        System.out.println(finalPrice);

        //explicit typecasting
        int p = 100;
        int fp = p + (int)18.90;
        System.out.println(fp);
        //it romve all the decimal values from the double 
    }
}
