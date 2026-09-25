package practice;

public class basic {
    
    public static void main(String[] args){
        // print somthing
        System.out.println("hello world");

        // creating variables
        String name = "ali";
        int age = 22;
        System.out.println("name:"+ name);
        System.out.println("age:" + age);

        // assigning value to new variable
        String surname = name;
        System.out.println("surname: "+ surname);

        //non-primitive types
        String name1 = "ubaid";
        System.out.println(name1.length());

        //indexing in strings
        System.out.println(name1.charAt(0));

        //length of string
        System.out.println(name1.length());

        //replace method (it never changes the original string)
        System.out.println(name1.replace("u", "U"));
        System.out.println(name1);

        //substring method
        System.out.println(name1.substring(2,5));


        //constant variable
        final float PI = 3.14F;
        System.out.println(PI);
        //now you can not change the value of PI


        //math class
        System.out.println(Math.max(5,10));
        System.out.println(Math.min(3,1));
        System.out.println(Math.sqrt(64));
        System.out.println(Math.abs(-4.7));
        System.out.println(Math.random());
        //if we want integer random number between 0 to 100
        System.out.println((int)(Math.random()*100));
    }
}
