import java.util.Scanner;

public class Mains{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = scan.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) { 
            arr[i] = scan.nextInt();
        }

        System.out.println("Duplicate elements in the array:");
        boolean foundDuplicates = false;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) { 
                    System.out.println(arr[i]);
                    foundDuplicates = true;
                    break; 
                }
            }
        }

        if (!foundDuplicates) {
            System.out.println("No duplicate");
        }

       
    }
}