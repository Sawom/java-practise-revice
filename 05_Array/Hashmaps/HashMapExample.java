package Hashmaps;
import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {
        Map<String, Integer> statusCounts = new HashMap<>();

        // 1. put & getOrDefault: স্ট্যাটাস কাউন্ট করা
        statusCounts.put("PAID", 12);
        statusCounts.put("PENDING", 3);
        statusCounts.put("PAID", 15); // একই key -> value আপডেট হয়ে যাবে

        int failedCount = statusCounts.getOrDefault("FAILED", 0);
        System.out.println("Failed: " + failedCount); // 0

        // 2. containsKey & remove
        if (statusCounts.containsKey("PENDING")) {
            statusCounts.remove("PENDING");
        }

        // 3. entrySet: key আর value একসাথে লুপ করা
        for (Map.Entry<String, Integer> entry : statusCounts.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}