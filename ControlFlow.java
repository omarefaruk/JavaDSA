public class ControlFlow {
    public static void main(String[] args) {
        int score = 72;


        //basic if statement 
        if (score >= 70) {
            System.out.println("First");
        } else if (score >= 60) {
            System.out.println("2:1");
        } else {
            System.out.println("Keep going");
        }

        // end of basic if statement


        //Ternary operator: Java's one-line if
        String result = (score >= 70) ? "Pass" : "Fail";
        // condition ? valueIfTrue : valueIfFalse


        //switch statements
        int day = 2;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;      // without break, it "falls through" into the next case!
            case 2:
                System.out.println("Tuesday");
                break;
            default:
                System.out.println("Other day");
        }


        //MODERN switch statement
        String name = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 6, 7 -> "Weekend";
            default -> "Other day";
        };  


        /*PART 2 LOOPS */
        // for (start; condition; update)
        for (int i = 0; i < 5; i++) {
            System.out.println(i);   // 0 1 2 3 4
        }

        int[] nums = {3, 7, 1};
        for (int n : nums) {
            System.out.println(n);
        }

        int count = 0;
        while (count < 3) {
            System.out.println(count);
            count++;
        }

        //The below does it at least once even if the argument is false
        int x = 10;
        do {
            System.out.println(x);   // still prints 10, even though the condition is false
        } while (x < 5);


        for (int i = 0; i < 10; i++) {
            if (i == 3) continue;  // skip this iteration only
            if (i == 6) break;     // exit the loop completely
            System.out.println(i); // 0 1 2 4 5
        }
        
        
    }
}
