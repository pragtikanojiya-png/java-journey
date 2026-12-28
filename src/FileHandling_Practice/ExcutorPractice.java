package FileHandling_Practice;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


    public class ExcutorPractice {
        public static void main(String[] args) {

            ExecutorService service =
                    Executors.newFixedThreadPool(3);

            service.execute(() ->
                    System.out.println("Task 1 running"));

            service.execute(() ->
                    System.out.println("Task 2 running"));

            service.execute(() ->
                    System.out.println("Task 3 running"));

            service.shutdown();
        }
    }

