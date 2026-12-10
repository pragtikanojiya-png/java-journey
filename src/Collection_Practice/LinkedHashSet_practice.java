package Collection_Practice;
import java.util.LinkedHashSet;
public class LinkedHashSet_practice {

        public static void main(String[] args) {
            // 1 & 2. Import and create LinkedHashSet<Integer>
            LinkedHashSet<Integer> numbers = new LinkedHashSet<>();

            // 3. Add elements (duplicates are ignored; first-seen order is preserved)
            numbers.add(10);
            numbers.add(20);
            numbers.add(30);
            numbers.add(40);
            numbers.add(10);
            numbers.add(20);
            numbers.add(50);

            // 4. Print all elements (maintains insertion order)
            System.out.println("Initial LinkedHashSet: " + numbers);

            // 5. Check whether 30 exists
            boolean hasThirty = numbers.contains(30);
            System.out.println("Contains 30? " + hasThirty);

            // 6. Remove 20
            numbers.remove(20);

            // 7. Print the final set
            System.out.println("Final LinkedHashSet: " + numbers);

            // 8. Print its size
            System.out.println("Total unique elements: " + numbers.size());
        }
    }

