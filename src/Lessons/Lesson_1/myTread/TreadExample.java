package Lessons.Lesson_1.myTread;

public class TreadExample  {
    public static void main(String[] args) {
        System.out.println("Основной поток");
        MyTread tread1 = new MyTread("tread 1");
        MyTread tread2 = new MyTread("tread 2");

        tread1.start();
        tread2.start();

        System.out.println("Поток завершился");
     }

}
