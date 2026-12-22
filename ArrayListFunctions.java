import java.util.*;

public class Main {
    public static void main(String[] args) {

        // 1. Create an ArrayList
        ArrayList<Integer> list = new ArrayList<>();

        // 2. add() - Add elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        System.out.println("ArrayList: " + list);

        // 3. add(index, element)
        list.add(2, 25);
        System.out.println("After adding: " + list);

        // 4. get() - Access an element
        System.out.println("Element at index 2: " + list.get(2));

        // 5. set() - Update an element
        list.set(1, 15);
        System.out.println("After updating: " + list);

        // 6. remove(index)
        list.remove(2);
        System.out.println("After removing index 2: " + list);

        // 7. remove(object)
        list.remove(Integer.valueOf(40));
        System.out.println("After removing 40: " + list);

        // 8. size()
        System.out.println("Size: " + list.size());

        // 9. contains()
        System.out.println("Contains 30: " + list.contains(30));

        // 10. indexOf()
        System.out.println("Index of 30: " + list.indexOf(30));

        // 11. lastIndexOf()
        list.add(30);
        System.out.println("Last index of 30: " + list.lastIndexOf(30));

        // 12. isEmpty()
        System.out.println("Is Empty: " + list.isEmpty());

        // 13. addAll()
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(60);
        list2.add(70);
        list.addAll(list2);
        System.out.println("After addAll: " + list);

        // 14. removeAll()
        list.removeAll(list2);
        System.out.println("After removeAll: " + list);

        // 15. retainAll()
        ArrayList<Integer> list3 = new ArrayList<>();
        list3.add(15);
        list3.add(30);
        list.retainAll(list3);
        System.out.println("After retainAll: " + list);

        // 16. clear()
        list.clear();
        System.out.println("After clear: " + list);

        // Add elements again
        list.add(50);
        list.add(10);
        list.add(40);
        list.add(20);
        list.add(30);

        // 17. sort() - Ascending
        Collections.sort(list);
        System.out.println("Ascending Order: " + list);

        // 18. Descending order
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("Descending Order: " + list);

        // 19. for loop
        System.out.println("Using for loop:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        // 20. for-each loop
        System.out.println("Using for-each loop:");
        for (int num : list) {
            System.out.println(num);
        }

        // 21. toArray()
        Object[] arr = list.toArray();
        System.out.println("Array elements:");
        for (Object obj : arr) {
            System.out.println(obj);
        }

        // 22. subList()
        System.out.println("SubList: " + list.subList(1, 3));

        // 23. clone()
        ArrayList<Integer> copy =
                (ArrayList<Integer>) list.clone();
        System.out.println("Cloned List: " + copy);

        // 24. ensureCapacity()
        list.ensureCapacity(100);
        System.out.println("Capacity increased.");

        // 25. trimToSize()
        list.trimToSize();
        System.out.println("Capacity trimmed.");

        // 26. getFirst() and getLast()
        System.out.println("First: " + list.get(0));
        System.out.println("Last: " + list.get(list.size() - 1));

        // 27. removeFirst() and removeLast()
        list.remove(0);
        list.remove(list.size() - 1);

        System.out.println("After removing first and last: " + list);
    }
}
