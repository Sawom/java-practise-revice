import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

record Order(String id, String status, double amount) {}

public class StreamLambdaDemo {
    public static void main(String[] args) {
        List<Order> orders = List.of(
            new Order("ORD-1", "PAID", 1200.0),
            new Order("ORD-2", "CANCELLED", 800.0),
            new Order("ORD-3", "PAID", 450.0),
            new Order("ORD-4", "PAID", 2500.0)
        );

        // PAID অর্ডারগুলো ফিল্টার -> amount বের করা (map) -> বড় থেকে ছোট সাজানো -> List-এ সংগ্রহ
        List<Double> topPaidAmounts = orders.stream()
            .filter(order -> order.status().equals("PAID"))   // Lambda
            .map(Order::amount)                               // Method reference (lambda-এর শর্টকাট)
            .sorted(Comparator.reverseOrder())
            .collect(Collectors.toList());                    // Java 16+ হলে .toList() ও হয়

        System.out.println(topPaidAmounts); // [2500.0, 1200.0, 450.0]
    }
}


/*
streamApi structure

Collection / Array / Generator
        │
        ▼
  [ 1. Source ]             .stream() / .parallelStream() / Stream.of()
        │
        ▼
  [ 2. Intermediate Ops ]   .filter()  ──▶  .map()  ──▶  .sorted()   (Lazy, Stream ফেরত দেয়)
        │
        ▼
  [ 3. Terminal Op ]        .toList() / .collect() / .count() / .findFirst()  (Eager, কাজ চালায়)

*/
