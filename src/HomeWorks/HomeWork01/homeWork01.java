package HomeWorks.HomeWork01;

public class homeWork01 {
    public static void main(String[] args)  throws InterruptedException{
        Thread thread = new Thread(new TaskRunnableHomeWork(1, 1_000_000,"Задача 1:  "));
        Thread thread1 = new Thread(new TaskRunnableHomeWork(1, 500_000, "Поток 1:  "));
        Thread thread2 = new Thread(new TaskRunnableHomeWork(500_001,1_000_000, "Поток 2:  "));
        thread.start();
//        thread1.start();
//        thread2.start();
        thread1.join();
        thread2.join();
        thread.join();
    }
}
