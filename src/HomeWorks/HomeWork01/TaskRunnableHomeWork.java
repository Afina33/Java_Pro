package HomeWorks.HomeWork01;

public class TaskRunnableHomeWork  implements Runnable{
    private Integer dataA;
    private Integer dataB;
    private String dataName;

    public TaskRunnableHomeWork(Integer dataA,Integer dataB, String dataName) {
        this.dataA = dataA;
        this.dataB = dataB;
        this.dataName = dataName;
    }

    @Override
    public void run() {
        for(int i = dataA; i <= dataB; i++){
            System.out.println(dataName +  i);
            try {
                Thread.sleep(5);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
                System.out.println(e);
                return;
            }
        }
    }
}
