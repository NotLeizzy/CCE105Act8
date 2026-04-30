package CCE105Act8;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        BinarySearchTree tree = new LinkedListBinarySearchTree();
        Scanner bst = new Scanner(System.in);

        int choice;

        System.out.println("School ID member look up System");

        do { 
            System.out.println(">>>>>> MENU <<<<<");
            System.out.println("1. Insert School ID");
            System.out.println("2. Search School ID");
            System.out.println("3. Delete School ID");
            System.out.println("4. Find Minimum School ID");
            System.out.println("5. Find Maximum School ID");
            System.out.println("6. Display In-order Traversal");
            System.out.println("7. Display Pre-order Traversal");
            System.out.println("8. Display Post-order Traversal");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice = bst.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter School ID to insert: ");
                    int idToInsert = bst.nextInt();
                    if (tree.insert(idToInsert)) {
                        System.out.println("School ID inserted successfully.");
                    } else {
                        System.out.println("School ID already exists.");
                    }
                    break;
                case 2:
                    System.out.print("Enter School ID to search: ");
                    int idToSearch = bst.nextInt();
                    if (tree.search(idToSearch)) {
                        System.out.println("School ID found.");
                    } else {
                        System.out.println("School ID not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter School ID to delete: ");
                    int idToDelete = bst.nextInt();
                    if (tree.delete(idToDelete)) {
                        System.out.println("School ID deleted successfully.");
                    } else {
                        System.out.println("School ID not found.");
                    }
                    break;
                case 4:
                    int minId = tree.findMin();
                    if (minId != -1) {
                        System.out.println("Minimum School ID: " + minId);
                    } else {
                        System.out.println("Tree is empty.");
                    }
                    break;
                case 5:
                    int maxId = tree.findMax();
                    if (maxId != -1) {
                        System.out.println("Maximum School ID: " + maxId);
                    } else {
                        System.out.println("Tree is empty.");
                    }
                    break;
                case 6:
                    tree.displayInOrder();
                    break;
                case 7:
                    tree.displayPreOrder();
                    break;
                case 8:
                    tree.displayPostOrder();
                    break;
                case 9:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 9);  
        bst.close();
    }
}