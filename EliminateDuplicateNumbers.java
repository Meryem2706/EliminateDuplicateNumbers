import java.util.Scanner;

public class EliminateDuplicateNumbers {

    
    public static int[] eliminateDuplicates(int[] list) {
        int[] temp = new int[list.length];
        int count = 0;

        for (int i = 0; i < list.length; i++) {
            boolean found = false;
            
           
            for (int j = 0; j < count; j++) {
                if (list[i] == temp[j]) {
                    found = true;
                    break;
                }
            }
            
            
            if (!found) {
                temp[count] = list[i];
                count++;
            }
        }

        
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[10];

        
        System.out.print("Enter ten numbers: ");
        for (int i = 0; i < 10; i++) {
            numbers[i] = input.nextInt();
        }

        int[] distinct = eliminateDuplicates(numbers);

        
        System.out.print("The distinct numbers are: ");
        for (int i = 0; i < distinct.length; i++) {
            System.out.print(distinct[i] + " ");
        }
        System.out.println();

        input.close();
    }
}
