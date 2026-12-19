package List;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
        // বাম পাশে Interface (List), ডান পাশে Implementation (ArrayList)
        List<String> skills = new ArrayList<>();
        skills.add("Java");
        skills.add("Spring Boot");
        skills.add("Java"); // Duplicate allowed

        System.out.println(skills.get(0));    // Java
        System.out.println(skills.size());      // 3

        List<String> queue = new LinkedList<>();
        queue.add("Order-1");
        queue.add("Order-2");
        queue.removeFirst(); // LinkedList / Deque স্টাইল
    }
}