package practice;

import java.util.Scanner;
public class userInput {
    
    public static void main(String[] args){
   //how to take input
   Scanner sc = new Scanner(System.in);   
    System.out.println("enter your name: ");
    String name = sc.nextLine();
    System.out.println(name);
    //for string

    System.out.println("enter your marks: ");
    float marks = sc.nextFloat();
    System.out.println(marks);;
    //for flaot

    System.out.println("enter the age: ");
    int age = sc.nextInt();
    System.out.println(age);
    //for int

}
}
