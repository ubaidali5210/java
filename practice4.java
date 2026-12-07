import java.util.*;

public class practice4 {
    
    public static void main(String[]args){

        // int[] marks = new int[3];
        // marks[0] = 97;
        // marks[1] = 98;
        // marks[2] = 99;
        // System.out.println(marks[0]);
        // System.out.println(marks[1]);
        // System.out.println(marks[2]);

        // int marks[] = {97,98,95};
        // for(int i=0; i<3; i++){
        //     System.out.println(marks[i]);
        // }

        // Que 1
        // Scanner sc = new Scanner(System.in);
        // int size = sc.nextInt();
        // int numbers[] = new int[size];
       
        // // input
        // for(int i=0;i<size;i++){
        //     numbers[i] = sc.nextInt();
        // }

        // // output
        // for(int i=0; i<size; i++){
        //     System.out.println(numbers[i]);
        // }


        // Que 2
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int number[] = new int[size];

        // input
        for(int i=0;i<size; i++){
             number[i] = sc.nextInt();
        }

        int find = 4;

        // ouput
        for(int i=0; i<size; i++){
           if(number[i] == find){
            System.out.println("find is found on index "+i);
           }
        }
        
    }
}
