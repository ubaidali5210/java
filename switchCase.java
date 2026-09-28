package practice;

import java.util.Scanner;

public class switchCase {
    
    public static void main(String[] agrs){
     
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. from 1 to 7 for choosing day");
        int day = sc.nextInt();

        switch(day){

            case 1:
                System.out.println("mondy");
                break;

            case 2:
                System.out.println("tuesday");
                break;
            
            case 3:
                System.out.println("wednesday");
                break;

            case 4:
                System.out.println("thursday");
                break;

            case 5:
                System.out.println("friday");
                break;

            case 6:
                System.out.println("saturday");
                break;

            case 7:
                System.out.println("sunday");
                break;

            default:
                System.out.println("i told you to write from 1 to 7 bitch");
        }
    }
}
