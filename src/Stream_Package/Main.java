package Stream_Package;

import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("Pragti", 85),
                new Student("Amit", 55),
                new Student("Rahul", 75),
                new Student("Neha", 45),
                new Student("Ankit", 90)
        );

        Map<String, List<Student>> result = students.stream()
                .collect(Collectors.groupingBy(
                        s -> s.marks >= 60 ? "Pass" : "Fail"
                ));

        result.forEach((status, studentList) -> {
            System.out.print(status + " = ");

            studentList.stream()
                    .map(s -> s.name)
                    .forEach(System.out::println);
        });
    }
}