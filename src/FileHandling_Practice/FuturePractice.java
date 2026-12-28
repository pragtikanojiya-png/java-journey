package FileHandling_Practice;

import java.util.concurrent.*;
public class FuturePractice {

        public static void main(String[] args) {

            ExecutorService service =
                    Executors.newFixedThreadPool(2);

            Future<Integer> result = service.submit(() -> {
                int a = 10;
                int b = 20;
                return a + b;
            });

            try {
                System.out.println("Result: " + result.get());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            service.shutdown();
        }
    }
