package practice;

import java.util.Arrays;

public class arrays {
    
   public static void main(String[] args){
   
    int physics = 90;
    int chemsitry = 89;
    int english = 96;

    int[] marks = new int[3];
    marks[0] = physics;
    marks[1] = chemsitry;
    marks[2] = english;

    System.out.println(marks[0]);
    System.out.println(marks[1]);
    System.out.println(marks[2]);

    //int[] marks = {90, 89, 96}; //another way to create array

    //finding length of array
    System.out.println(marks.length);

    //sort 
    System.out.println(marks[0]);
    Arrays.sort(marks); //it sort it ascanding order by default
    System.out.println(marks[0]);

    //creating 2d array
    int [][] finalmarks = {{90,89,96},{95, 92, 88}};
    System.out.println(finalmarks[0][0]);


   } 
}
