package Collection_Practice;


    import java.util.Comparator;
import java.util.TreeSet;
public class TreeSetReverse{
    public static void main(String[] args) {
            // 1. Create a TreeSet sorted in descending order using Comparator.reverseOrder()
            TreeSet<Integer> numbers = new TreeSet<>(Comparator.reverseOrder());

            // 2. Add elements
            numbers.add(10);
            numbers.add(50);
            numbers.add(20);
            numbers.add(40);
            numbers.add(30);

            // 3. Print the TreeSet (descending order)
            System.out.println("TreeSet: " + numbers);

            // 4. First element is now the largest in the descending set
            System.out.println("First: " + numbers.first());

            // 5. Last element is now the smallest in the descending set
            System.out.println("Last: " + numbers.last());
        }
    }

