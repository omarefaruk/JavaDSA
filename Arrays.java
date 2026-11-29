public class Arrays {
    public static void main(String[] args) {
        //string example
       // String []names = {"omare", "vishal"};

        //int example 
    /*     int []arr = {1, 4, 5, 6, 8};

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
*/

/*

        int[] arr = {10, 20 , 30, 40, 50};
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        System.out.println(sum);

*/

//Find the largest Element

/*
        int[] arr = {20, 30, 50, 80, 90};
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
                if (arr[i] > max) {
                max = arr[i];
            }
        }
    System.out.println(max);

*/


// Find the positive, negative and zero from array 

/*
        int[] arr = {2, 5, -6, 7, 0, 8};
        int positive = 0;
        int negative = 0;
        int zero = 0;
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                positive++;
            }

            else if (arr[i] < 0) {
                negative++;
            }

            else {
                zero++;
            }
        }

        System.out.println(positive);
        System.out.println(negative);
        System.out.println(zero);

*/


        //REVERSE AN ARRAY 
        // One pointer starts at each end, they swap values and move inward until they meet.
        int[] arr = {10, 20 , 30, 40, 50};
    
        int left = 0; // starts at the first index
        int right = arr.length - 1; // starts at the last index
       

        while (left  < right) { // stop when the pointers meet or cross
            // swap: temp saves the left value before it gets overwritten
            int temp = arr[left]; 
            arr [left] = arr[right];
            //the below becomes the temp smaller number in the iteration
            arr [right] = temp;

            left++;
            right--;
        }

        for (int num: arr) {
            System.out.println(num);
        }


    }
}
