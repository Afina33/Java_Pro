package Lessons.Lesson_1;

public class ThreadStateDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(
                () -> {
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                });
        System.out.println("Начальный запуск " + thread.getState()); // New
        thread.start();
        System.out.println("After Start " + thread.getState());
        Thread.sleep(300);
        System.out.println("White sleeping " + thread.getState());
        thread.join();
        System.out.println("After completion " + thread.getState());
    }
}
