
import java.util.Stack;
import java.util.LinkedList;
import java.util.Queue;

public class RetailOrderPipeline {

    // Stack – Undo last billing action
    static Stack<String> actionStack = new Stack<>();

    static void performAction(String action) {
        actionStack.push(action);
        System.out.println("Action performed: " + action);
    }

    static void undoAction() {
        if (actionStack.isEmpty()) {
            System.out.println("Nothing to undo."); return;
        }
        String undone = actionStack.pop();
        System.out.println("Undo: " + undone);
    }

    // Queue – Order fulfillment pipeline (FIFO)
    static Queue<String> orderQueue = new LinkedList<>();

    static void enqueueOrder(String order) {
        orderQueue.offer(order);
        System.out.println("Order queued: " + order);
    }

    static void processOrder() {
        if (orderQueue.isEmpty()) {
            System.out.println("No orders pending."); return;
        }
        String order = orderQueue.poll();
        System.out.println("Processing order: " + order);
    }

    // Binary Search Tree – Product catalog lookup
    static class BSTNode {
        String productCode;
        double price;
        BSTNode left, right;
        BSTNode(String code, double price) {
            this.productCode = code; this.price = price;
        }
    }

    static BSTNode insert(BSTNode root, String code, double price) {
        if (root == null) return new BSTNode(code, price);
        if (code.compareTo(root.productCode) < 0)
            root.left = insert(root.left, code, price);
        else if (code.compareTo(root.productCode) > 0)
            root.right = insert(root.right, code, price);
        return root;
    }

    static BSTNode search(BSTNode root, String code) {
        if (root == null || root.productCode.equals(code)) return root;
        return code.compareTo(root.productCode) < 0
            ? search(root.left, code)
            : search(root.right, code);
    }

    public static void main(String[] args) {
        System.out.println("=== STACK: Billing Undo ===");
        performAction("Add Biscuits x3");
        performAction("Add Oil x1");
        performAction("Apply 10% Discount");
        undoAction();  // Undo discount
        undoAction();  // Undo oil

        System.out.println("\n=== QUEUE: Order Pipeline ===");
        enqueueOrder("ORD-1001: 3x Biscuits");
        enqueueOrder("ORD-1002: 1x Oil");
        enqueueOrder("ORD-1003: 2x Shampoo");
        processOrder();
        processOrder();

        System.out.println("\n=== BST: Product Catalog ===");
        BSTNode catalog = null;
        catalog = insert(catalog, "P003", 95.0);
        catalog = insert(catalog, "P001", 40.0);
        catalog = insert(catalog, "P005", 250.0);
        catalog = insert(catalog, "P002", 180.0);
        BSTNode found = search(catalog, "P002");
        if (found != null)
            System.out.println("Found: " + found.productCode + " @ Rs." + found.price);
        else System.out.println("Product not found.");
    }
}