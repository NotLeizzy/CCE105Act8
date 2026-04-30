package CCE105Act8;

public class LinkedListBinarySearchTree implements BinarySearchTree {
    private Node root;
    private int count;

    public LinkedListBinarySearchTree() {
        root = null;
        count = 0;
    }

    @Override
    public boolean insert(int data) {
        Node newNode = new Node(data);

        if (isEmpty()) {
            root = newNode;
            count++;
            return true;
        }

        Node current = root;

        while (true) {
            if (data == current.getData()) {
                return false; // duplicate
            }

            if (data < current.getData()) {
                if (current.getLeft() == null) {
                    current.setLeft(newNode);
                    count++;
                    return true;
                }
                current = current.getLeft();
            } else {
                if (current.getRight() == null) {
                    current.setRight(newNode);
                    count++;
                    return true;
                }
                current = current.getRight();
            }
        }
    }

    public boolean search(int data) {
        Node current = root;

        while (current != null) {
            if (data == current.getData()) {
                return true;
            }

            if (data < current.getData()) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }

        return false;
    }

    public boolean delete(int data) {
        if (!search(data)) {
            return false; // not found
        }

        root = deleteRec(root, data);
        count--; // update count only if deleted
        return true;
    }

    private Node deleteRec(Node node, int data) {
        if (node == null) {
            return null;
        }

        if (data < node.getData()) {
            node.setLeft(deleteRec(node.getLeft(), data));
        } else if (data > node.getData()) {
            node.setRight(deleteRec(node.getRight(), data));
        } else {
            // Case 1: No child
            if (node.getLeft() == null && node.getRight() == null) {
                return null;
            }

            // Case 2: One child
            if (node.getLeft() == null) {
                return node.getRight();
            }
            if (node.getRight() == null) {
                return node.getLeft();
            }

            // Case 3: Two children
            int minValue = findMinRec(node.getRight());
            node.setData(minValue);
            node.setRight(deleteRec(node.getRight(), minValue));
        }

        return node;
    }

        public int findMin() {
        if (isEmpty()) {
            return -1; // sentinel value
        }
        return findMinRec(root);
    }

    public int findMax() {
        if (isEmpty()) {
            return -1; // sentinel value
        }
        return findMaxRec(root);
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int getCount() {
        return count;
    }

    private int findMinRec(Node node) {
        while (node.getLeft() != null) {
            node = node.getLeft();
        }
        return null == node ? Integer.MIN_VALUE : node.getData();
    }

    private int findMaxRec(Node node) {
        while (node.getRight() != null) {
            node = node.getRight();
        }
        return null == node ? Integer.MIN_VALUE : node.getData();
    }

    public void displayInOrder() {
        System.out.print("In-order traversal: ");
        
        if (root == null) {
            System.out.print("[empty]");
        } else {
            displayInOrderRec(root);
        }
        
        System.out.println();
    }

    private void displayInOrderRec(Node node) {
        if (node != null) {
            displayInOrderRec(node.getLeft());
            System.out.print(node.getData() + " ");
            displayInOrderRec(node.getRight());
        }
    }

    public void displayPreOrder() {
        System.out.print("Pre-order traversal: ");
        if (root == null) {
            System.out.print("[empty]");
        } else {
            displayPreOrderRec(root);
        }
        System.out.println();
    }

    private void displayPreOrderRec(Node node) {
        if (node != null) {
            System.out.print(node.getData() + " ");
            displayPreOrderRec(node.getLeft());
            displayPreOrderRec(node.getRight());
        }
    }

    public void displayPostOrder() {
    System.out.print("Post-order traversal: ");
    
    if (root == null) {
        System.out.print("[empty]");
    } else {
        displayPostOrderRec(root);
    }
    
    System.out.println();
    }

    private void displayPostOrderRec(Node node) {
        if (node != null) {
            displayPostOrderRec(node.getLeft());
            displayPostOrderRec(node.getRight());
            System.out.print(node.getData() + " ");
        }
    }
}