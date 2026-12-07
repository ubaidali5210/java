import java.util.*;


public class practice {


    public static void main(String[] args) {

        //output
        System.out.println("hello world");

        Scanner sc = new Scanner(System.in);
        //int a = sc.nextInt();
        // int b = sc.nextInt();
        
        // for(int a=0 ; a<=10; a++){
        //     System.out.println(a+" ");
        // }

        // int i = 0;
        // while(i<11){
        //     System.out.println(i);
        //     i=i+1;
        // }

        // int i = 0;
        // do{
        //    System.out.println(i); 
        //    i = i+1;
        // }while(i<11);

    //    int n = 4;
    //    int sum = 0;
    //     for(int i=1;i<=n;i++){
    //         sum = sum + i;
    //         System.out.println(sum);
    //     }
        
    int n =2;
    int result = 0;
    for(int i=1;i<=10;i++){
        result = n * i;
        System.out.println(result);
    }

    }
}