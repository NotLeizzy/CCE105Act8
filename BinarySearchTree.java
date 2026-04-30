package CCE105Act8;

public interface BinarySearchTree {
    boolean insert(int data);
    boolean search(int data);
    boolean delete(int data);
    int findMin();
    int findMax();
    boolean isEmpty();
    int getCount();
    void displayInOrder();
    void displayPreOrder();
    void displayPostOrder();

}
