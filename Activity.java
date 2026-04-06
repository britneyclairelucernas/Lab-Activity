package Lab;

public class Activity {

    public static void main(String[] args) {
        
        int numbers[][] = {
            {100,200,300,400},
            {10,20,30,40},
            {1,2,3,4},
            {5,15,30,90}
        };

        System.out.println("Original Array:");
        for(int i = 0; i < numbers.length; i++) {
            for(int j = 0; j < numbers[i].length; j++) {
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }
        
        System.out.println(" ");

        int x = -1, y = -1;
        for(int i = 0; i < numbers.length; i++) {
            for(int j = 0; j < numbers[i].length; j++) {
                if(numbers[i][j] == 15) {
                    x = i;
                    y = j;
                    System.out.println("15 found at index: (" + x + ", " + y + ")");
                    numbers[i][j] = 99; 
                }
            }
        }
        System.out.println(" ");

        System.out.println("Updated Array:");
        for(int i = 0; i < numbers.length; i++) {
            for(int j = 0; j < numbers[i].length; j++) {
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }
    }  

} 