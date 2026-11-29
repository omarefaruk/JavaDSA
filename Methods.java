public class Methods {
    public static void main(String[] args) {
        
     int total = add(3, 4);   // works because add is static
        System.out.println(total);
        greet("Omar");
    
    }

    public static int add(int a, int b) {
        return a + b;
    }

    //Part	            Meaning
    //public	        Access modifier: who can call it
    //static	        Belongs to the class, not an object (more below)
    //int	            Return type: what it gives back
    //add	            Method name, in camelCase
    //(int a, int b)	Parameters: type first, then name

    public static void greet(String name) { 
        System.out.println("Salaam, " + name);
    }
    
}
