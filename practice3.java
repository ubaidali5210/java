import java.util.*;

public class practice3 {

    // que 1 
    // public static void printName(String name){
    //     System.out.println(name);
    //     return;
    // }


    // que 2
    // public static int calSum(int a, int b){
    //     int sum = a + b;
    //     return sum;
    // }

    // que 3
    // public static int calmul(int a, int b){
    //     int mul = a * b;
    //     return mul;
    // }

    // que 4
    public static void facto(int a){
        int f = 1;
        for(int i=a;i>0;i--){
            f = f * i;
        }
        System.out.println(f);
    }

    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
       
        // Que 1
        // String name = sc.next();
        
        // printName(name);


        // Que 2
        // int a = sc.nextInt();
        // int b = sc.nextInt();

        // int sum = calSum(a,b);
        // System.out.println(sum);


        // Que 3
        // int a = sc.nextInt();
        // int b = sc.nextInt();

        // int mul = calmul(a,b);
        // System.out.println(mul);


        // Que 4
        int a = sc.nextInt();

        facto(a);
    }
}
