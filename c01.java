
import java.util.Arrays;

public class RetailInventorySorter {

    static class Product {
        String name;
        double price;
        int quantity;
        double salesVelocity;

        Product(String name, double price, int qty, double vel) {
            this.name = name; this.price = price;
            this.quantity = qty; this.salesVelocity = vel;
        }
        public String toString() {
            return name + " | Price: " + price + " | Qty: " + quantity;
        }
    }

    // Merge Sort by price (ascending)
    static void mergeSort(Product[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    static void merge(Product[] arr, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        Product[] L = new Product[n1], R = new Product[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[l + i];
        for (int j = 0; j < n2; j++) R[j] = arr[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i].price <= R[j].price) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // Quick Sort by sales velocity (descending)
    static void quickSort(Product[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(Product[] arr, int low, int high) {
        double pivot = arr[high].salesVelocity;
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].salesVelocity >= pivot) {  // descending
                i++;
                Product tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
            }
        }
        Product tmp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = tmp;
        return i + 1;
    }

    public static void main(String[] args) {
        Product[] inventory = {
            new Product("Rice (5kg)", 250.0, 500, 8.5),
            new Product("Cooking Oil", 180.0, 300, 12.0),
            new Product("Detergent", 95.0,  200, 5.2),
            new Product("Biscuits",  40.0,  800, 15.3),
            new Product("Shampoo",   120.0, 150, 3.8)
        };

        System.out.println("-- Sorted by Price (Merge Sort) --");
        mergeSort(inventory, 0, inventory.length - 1);
        for (Product p : inventory) System.out.println(p);

        System.out.println("\n-- Sorted by Sales Velocity (Quick Sort, desc) --");
        quickSort(inventory, 0, inventory.length - 1);
        for (Product p : inventory) System.out.println(p);
    }
}