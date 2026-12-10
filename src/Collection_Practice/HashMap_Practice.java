package Collection_Practice;

import java.util.Map;
import java.util.HashMap;
public class HashMap_Practice {
    public static void main(String[] args) {
   /*     HashMap<Integer, String> student = new HashMap<>();
        student.put(101, "Pragti");
        student.put(102, "Patrick");
        student.put(103, "David");
        student.put(104, "aarav");
        student.put(105, "aarya");
        student.put(106, "Saanvi");
        student.put(107, "ashu");
        System.out.println(student.get(102));
        System.out.println("find student by value " + student.containsValue("aarav"));
        System.out.println("find student by key " + student.containsKey(108));
        student.remove(107);
        System.out.println("after removal");
        System.out.println(student);
        student.put(102, "riya");
        System.out.println(student);
        int count=0;
        for (Map.Entry<Integer, String> entry : student.entrySet()) {

            System.out.println("ID: " + entry.getKey());
            System.out.println("Name: " + entry.getValue());
                count++;
        }
        System.out.println(count);
        */
/*
        HashMap<String,Integer> result=new HashMap<>();
        result.put("a",1);
        result.put("b",2);
        result.put("c",3);
        result.put("d",4);
        result.put("e",5);
        result.put("f",6);
        result.put("g",7);
        result.put("h",8);
        for(String key:result.keySet()){
            System.out.print(key+" ");
        }
        int sum=0;
        for(Integer value : result.values()) {
            System.out.print(value+" ");
            sum+=value;
        }
        System.out.println(sum);
    }
}
*/
        String sentence = "java is easy and java is powerful";

        String[] word = sentence.split(" ");

        HashMap<String, Integer> frequency = new HashMap<>();

        for (String words : word) {

            frequency.put(words, frequency.getOrDefault(words, 0) + 1);

        }

        System.out.println(frequency);
    }
}