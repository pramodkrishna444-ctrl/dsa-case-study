
public class ShoppingCart {

    static class Item {
        String name;
        double price;
        int quantity;
        Item next;

        Item(String name, double price, int qty) {
            this.name = name; this.price = price;
            this.quantity = qty; this.next = null;
        }
    }

    Item head = null;

    // Add item at end
    void addItem(String name, double price, int qty) {
        Item newItem = new Item(name, price, qty);
        if (head == null) { head = newItem; return; }
        Item curr = head;
        while (curr.next != null) curr = curr.next;
        curr.next = newItem;
        System.out.println("Added: " + name);
    }

    // Remove item by name
    void removeItem(String name) {
        if (head == null) { System.out.println("Cart empty"); return; }
        if (head.name.equals(name)) { head = head.next;
            System.out.println("Removed: " + name); return; }
        Item curr = head;
        while (curr.next != null && !curr.next.name.equals(name))
            curr = curr.next;
        if (curr.next == null) System.out.println("Item not found: " + name);
        else { curr.next = curr.next.next;
               System.out.println("Removed: " + name); }
    }

    // Update quantity
    void updateQuantity(String name, int newQty) {
        Item curr = head;
        while (curr != null) {
            if (curr.name.equals(name)) {
                curr.quantity = newQty;
                System.out.println("Updated " + name + " qty to " + newQty);
                return;
            }
            curr = curr.next;
        }
        System.out.println("Item not found: " + name);
    }

    // Floyd's Cycle Detection (guard against corrupted carts)
    boolean hasCycle() {
        Item slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    // Display cart & total
    void displayCart() {
        double total = 0;
        Item curr = head;
        System.out.println("\n--- Shopping Cart ---");
        while (curr != null) {
            double subtotal = curr.price * curr.quantity;
            System.out.printf("%-15s x%d  @ Rs.%.2f  = Rs.%.2f%n",
                curr.name, curr.quantity, curr.price, subtotal);
            total += subtotal;
            curr = curr.next;
        }
        System.out.printf("Total: Rs.%.2f%n", total);
        System.out.println("Cycle detected: " + hasCycle());
    }

    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Biscuits", 40.0, 3);
        cart.addItem("Cooking Oil", 180.0, 1);
        cart.addItem("Shampoo", 120.0, 2);
        cart.displayCart();
        cart.updateQuantity("Biscuits", 5);
        cart.removeItem("Shampoo");
        cart.displayCart();
    }
}