/*import java.util.ArrayList;
import java.util.function.Predicate;

public class Java8Practice {
    public static void main(String[] args) {
        ArrayList <Integer> list= new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        Predicate<Integer> predicate=n->n%2==0;

        for (Integer n : list) {
            if (predicate.test(n)) {
                System.out.println(n);
            }
        }
    }
}
*/
/*
import java.util.function.Function;

public class Java8Practice {
    public static void main(String[] args) {
       Function<String,String> function = name-> name.toUpperCase();
       System.out.println(function.apply("Hello"));
       System.out.println(function.apply("World"));
       System.out.println(function.apply("Hello"));
       System.out.println(function.apply("World"));
    }
}
*/


/*
import java.util.ArrayList;
import java.util.function.Consumer;

public class Java8Practice {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Pragti");
        names.add("Rahul");
        names.add("Aman");
        names.add("Priya");

        Consumer<String> consumer = name -> System.out.println(name);

        for (String name : names) {
            consumer.accept(name);
        }
    }
}
*/
/*
import java.util.function.Supplier;

public class Java8Practice {
    public static void main(String[] args) {

        Supplier<Integer> supplier =
                () -> (int)(Math.random() * 100) + 1;

        System.out.println(supplier.get());
    }
}
*/

import java.util.function.Function;

public class Java8Practice {
    public static void main(String[] args) {
        Function<Integer, Integer> multiply = n -> n * 2;
        Function<Integer, Integer> add = n -> n + 10;

        Function<Integer, Integer> result = multiply.compose(add);
        System.out.println(result.apply(5));
    }
}