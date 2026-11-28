public class basics {
    

    public static void main(String[] args) {

        // Hello World 
        /*
        System.out.println("Hello World");
        */

       //Primitive Data Types 
       int number = 10;
       double price = 9.99;
       char grade = 'A';
       boolean isJavaFun = true;

        //Non-Primitive Data Types
        String greeting = "Hello";
        int[] numbers = {1, 2, 3, 4, 5}; 

        int total = add(1, 2);

        System.out.println(total);

    }

    public static int add(int a, int b) {
        return a + b;
    }

}
