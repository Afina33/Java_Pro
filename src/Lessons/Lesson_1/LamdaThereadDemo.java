package Lessons.Lesson_1;

public class LamdaThereadDemo {
    public static void main(String[] args) {
        Thread thread1 = new Thread(()-> {
                    for (int i = 0; i < 7; i++){
                        System.out.println("Lambda " + i);
                        try {
                            Thread.sleep(400);
                        }catch (InterruptedException e){
                            Thread.currentThread().interrupt();
                        }
                    }
        });
        thread1.start();

        String massege = "Hallo";
        Thread thread2 = new Thread(()-> {
            System.out.println("Процес " + massege);},
                "Lambda Worker"
        );
        thread2.start();
    }
}
