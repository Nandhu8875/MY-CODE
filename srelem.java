import java.util.*;

class srelem {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = scan.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) { 
            arr[i] = scan.nextInt();
        }

        System.out.print("Enter the element to search for: ");
        int searchElement = scan.nextInt();
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] == searchElement) {
                System.out.println("Element found at index: " + i);
                found = true;
                break;
            }
        }

        
        if (found) {
            System.out.println("Value is found.");
        } else {
            System.out.println("Value not found.");
        }

    }
}
