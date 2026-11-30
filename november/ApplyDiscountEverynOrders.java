// Date:30-11-2026
// Problem title: 1357. Apply Discount Every n Orders
// problem link: https://leetcode.com/problems/apply-discount-every-n-orders/description/?envType=daily-question&envId=2026-11-30
import java.util.HashMap;
import java.util.Map;

public class ApplyDiscountEverynOrders {

    // Approach 1: Using a HashMap to store the product prices and a counter to
    // track the number of orders. When the count reaches n, apply the discount to
    // the total bill.
    class Cashier {
        Map<Integer, Integer> map = new HashMap<>();
        int n;
        int discount;
        int count = 0;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            for (int i = 0; i < products.length; i++) {
                map.put(products[i], prices[i]);
            }
            this.discount = discount;
        }

        public double getBill(int[] product, int[] amount) {
            double bill = 0;
            for (int i = 0; i < product.length; i++) {
                bill += map.get(product[i]) * amount[i];
            }
            count++;
            return (count % n == 0) ? bill * ((100.0 - discount) / 100) : bill;
        }
    }

    // Approach 2: Using a HashMap to store the product prices and a counter to
    // class Cashier {
    //     private int n, count = 0, discount;
    //     private Map<Integer, Integer> price = new HashMap<>();

    //     public Cashier(int n, int discount, int[] products, int[] prices) {
    //         this.n = n;
    //         this.discount = discount;
    //         for (int i = 0; i < products.length; i++)
    //             price.put(products[i], prices[i]);
    //     }

    //     public double getBill(int[] product, int[] amount) {
    //         double bill = 0;
    //         for (int i = 0; i < product.length; i++)
    //             bill += price.get(product[i]) * (double) amount[i];
    //         return ++count % n == 0 ? bill * (100 - discount) / 100.0 : bill;
    //     }
    // }

    public static void main(String[] args) {
        Cashier obj = new ApplyDiscountEverynOrders().new Cashier(3, 50, new int[] { 1, 2, 3, 4, 5, 6, 7 },
                new int[] { 100, 200, 300, 400, 300, 200, 100 });
        System.out.println(obj.getBill(new int[] { 1, 2 }, new int[] { 1, 2 }));
        System.out.println(obj.getBill(new int[] { 3, 7 }, new int[] { 10, 10 }));
        System.out.println(obj.getBill(new int[] { 1, 2 }, new int[] { 1, 2 }));
        System.out.println(obj.getBill(new int[] { 4 }, new int[] { 3 }));
        System.out.println(obj.getBill(new int[] { 7, 3 }, new int[] { 10, 10 }));
    }
}
