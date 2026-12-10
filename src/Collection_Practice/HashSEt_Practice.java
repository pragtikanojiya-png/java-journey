package Collection_Practice;
import java.util.HashSet;
public class HashSEt_Practice {


        public static void main(String[] args) {
            // 1. Create HashSet<Integer>
            HashSet<Integer> numbers = new HashSet<>();

            // 2. Add elements (duplicates 10 and 20 will be ignored automatically)
            numbers.add(10);
            numbers.add(20);
            numbers.add(30);
            numbers.add(40);
            numbers.add(10);
            numbers.add(20);
            numbers.add(50);

            // 3. Print all elements (order is not guaranteed in a HashSet)
            System.out.println("Initial HashSet: " + numbers);

            // 4. Check whether 30 exists using contains()
            boolean hasThirty = numbers.contains(30);
            System.out.println("Contains 30? " + hasThirty);

            // 5. Remove 20
            boolean removedTwenty = numbers.remove(20);
            System.out.println("Removed 20? " + removedTwenty);

            // 6. Print the final HashSet
            System.out.println("Final HashSet: " + numbers);

            // 7. Print the total number of unique elements
            System.out.println("Total unique elements: " + numbers.size());
        }
    }

