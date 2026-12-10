package Collection_Practice;
import java.util.Vector;
import java .util.Enumeration;
public class Vector_Practice {

/*
        public static void demonstrateCapacityManagement() {
            Vector<Integer> numbers = new Vector<>(5);

            // 1. Add 6 integer elements (triggers growth past initial capacity of 5)
            for (int i = 1; i <= 6; i++) {
                numbers.add(i * 10);
            }

            // 2. Print size and capacity (size = 6, capacity = 10 after doubling)
            System.out.println("After adding 6 elements -> Size: " + numbers.size()
                    + ", Capacity: " + numbers.capacity());

            // 3. Ensure capacity of at least 20
            numbers.ensureCapacity(20);

            // 4. Print updated capacity (at least 20)
            System.out.println("After ensureCapacity(20) -> Size: " + numbers.size()
                    + ", Capacity: " + numbers.capacity());

            // 5. Trim unused capacity to match current size
            numbers.trimToSize();

            // 6. Print final capacity (equals size, i.e., 6)
            System.out.println("After trimToSize() -> Size: " + numbers.size()
                    + ", Capacity: " + numbers.capacity());
        }

        public static void main(String[] args) {
            demonstrateCapacityManagement();
        }
    }
*/
/*

        public static void demonstrateLegacyMethods() {
            Vector<String> students = new Vector<>();

            // 1. Add 5 names using addElement()
            addFiveStudents(students);

            // 2. Display an element using elementAt() (0-based index)
            displayStudentAtIndex(students, 2);

            // 3. Display first and last elements
            displayFirstAndLast(students);

            // 4. Update an element using setElementAt(element, index)
            updateStudentAtIndex(students, 1, "Priya");

            // 5. Remove an element using removeElement(object)
            removeStudentByName(students, "Karan");

            // 6. Print updated Vector
            printUpdatedVector(students);
        }

        private static void addFiveStudents(Vector<String> students) {
            students.addElement("Aarav");
            students.addElement("Rohan");
            students.addElement("Ananya");
            students.addElement("Karan");
            students.addElement("Meera");
        }

        private static void displayStudentAtIndex(Vector<String> students, int index) {
            System.out.println("Element at index " + index + ": " + students.elementAt(index));
        }

        private static void displayFirstAndLast(Vector<String> students) {
            System.out.println("First student: " + students.firstElement());
            System.out.println("Last student: " + students.lastElement());
        }

        private static void updateStudentAtIndex(Vector<String> students, int index, String newName) {
            students.setElementAt(newName, index);
        }

        private static void removeStudentByName(Vector<String> students, String name) {
            boolean removed = students.removeElement(name);
            System.out.println("Removed \"" + name + "\": " + removed);
        }

        private static void printUpdatedVector(Vector<String> students) {
            System.out.println("Updated Vector: " + students);
        }

        public static void main(String[] args) {
            demonstrateLegacyMethods();
        }
    }
*/

        public static void countEvenOddWithEnumeration() {
            Vector<Integer> numbers = createTenIntegers();
            Enumeration<Integer> en = numbers.elements();

            int evenCount = 0;
            int oddCount = 0;

            System.out.print("Elements: ");
            while (en.hasMoreElements()) {
                int value = en.nextElement();
                System.out.print(value + " ");

                if (value % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
            }

            System.out.println();
            System.out.println("Even count: " + evenCount);
            System.out.println("Odd count: " + oddCount);
        }

        private static Vector<Integer> createTenIntegers() {
            Vector<Integer> vector = new Vector<>();
            int[] sample = {12, 7, 25, 4, 19, 8, 31, 16, 3, 22};
            for (int n : sample) {
                vector.add(n);
            }
            return vector;
        }

        public static void main(String[] args) {
            countEvenOddWithEnumeration();
        }
    }