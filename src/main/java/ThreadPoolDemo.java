import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolDemo {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        for (int i = 0; i < 10; i++) {
            int taskId=i;
            executorService.submit(()->{
                String threadName = Thread.currentThread().getName();

                System.out.println("Task "+taskId+" is processed by"+threadName);

                try{
                    Thread.sleep(1000);
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }
                System.out.println("Task " + taskId +
                        " completed by " + threadName);

            });

        }
        executorService.shutdown();

    }
}
