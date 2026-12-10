package Collection_Practice;

    import java.util.TreeSet;

    public class TreeSetPractice {
        public static void main(String[] args) {
            // 1 & 2. Import and create TreeSet<Integer>
            TreeSet<Integer> numbers = new TreeSet<>();

            // 3. Add elements (duplicates are removed; sorted in ascending order)
            numbers.add(50);
            numbers.add(20);
            numbers.add(40);
            numbers.add(10);
            numbers.add(30);
            numbers.add(20);
            numbers.add(10);

            // 4. Print all elements
            System.out.println("Initial TreeSet: " + numbers);

            // 5. Check whether 30 exists using contains()
            System.out.println("Contains 30? " + numbers.contains(30));

            // 6. Remove 40
            numbers.remove(40);

            // 7 & 8. Print first and last elements
            System.out.println("First element: " + numbers.first());
            System.out.println("Last element: " + numbers.last());

            // 9. Print the final TreeSet
            System.out.println("Final TreeSet: " + numbers);

            // 10. Print the total number of unique elements
            System.out.println("Total unique elements: " + numbers.size());



                    numbers.add(10);
                    numbers.add(20);
                    numbers.add(30);
                    numbers.add(40);
                    numbers.add(50);

                    System.out.println("First: " + numbers.first());
                    System.out.println("Last: " + numbers.last());
                    System.out.println("Higher than 30: " + numbers.higher(30));
                    System.out.println("Lower than 30: " + numbers.lower(30));
                    System.out.println("Ceiling of 25: " + numbers.ceiling(25));

            System.out.println(numbers.higher(50));
            System.out.println(numbers.lower(10));
            System.out.println(numbers.ceiling(60));
            System.out.println(numbers.floor(5));
                }
            }


