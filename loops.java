package practice;

import java.util.Scanner;

public class loops {

    public static void main(String[] args){

    Scanner sc = new Scanner(System.in);
    System.out.println("enter the number for loop");
    int n = sc.nextInt();

   // for (int i=0; i<n+1; i++){
 //       if(i%2 == 0){
   //         System.out.println("even");
   //     }
   //     else{
   //     System.out.println(i);
  //      }
  //  }
    //while loop
 //   int i = 0;
 //   while(i<n+1){
//        System.out.println(i);
//        i++;
//    }

    //do while loop
    int i =0;
    do{
        System.out.println(i);
        i++;
    }while(i<n+1);
}
    
}
