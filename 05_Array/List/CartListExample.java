package List;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CartListExample {
    public static void main(String[] args) {
        List<String> cart = new ArrayList<>();

        // 1. add: আইটেম যোগ করা
        cart.add("Keyboard");
        cart.add("Mouse");
        cart.add("USB Hub");
        cart.add("Expired Coupon");

        // 2. isEmpty & size: লিস্ট খালি কি না এবং কয়টা আইটেম আছে
        if (!cart.isEmpty()) {
            System.out.println("Total items: " + cart.size());
        }

        // 3. get: নির্দিষ্ট ইনডেক্সের আইটেম পড়া
        System.out.println("First item: " + cart.get(0));

        // 4. contains: আইটেম আছে কি না চেক করা
        if (cart.contains("Mouse")) {
            System.out.println("Mouse is in the cart.");
        }

        // 5. set: নির্দিষ্ট ইনডেক্সের ভ্যালু বদলানো
        cart.set(2, "Mechanical Hub");

        // 6. removeIf: শর্ত অনুযায়ী আইটেম বাদ দেওয়া
        cart.removeIf(item -> item.startsWith("Expired"));

        // 7. remove: নির্দিষ্ট আইটেম (বা ইনডেক্স) বাদ দেওয়া
        cart.remove("Mouse");

        // 8. sort: সাজানো (alphabetical / ascending)
        cart.sort(Comparator.naturalOrder());

        // final result
        System.out.println("Final cart (" + cart.size() + "): " + cart);
    }
}