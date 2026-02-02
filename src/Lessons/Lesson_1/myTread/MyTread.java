package Lessons.Lesson_1.myTread;

public class MyTread extends  Thread {
    private  String threadName;

    public MyTread(String name) {
        this.threadName = name;
        setName(name);
    }

    @Override
    public void run() {
        System.out.println(threadName + "имя потока");
        for (int i = 0; i < 5; i++){
            System.out.println(threadName + ": counter = " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(threadName + " прерван");
                e.printStackTrace();
            }
        }
    }

}
