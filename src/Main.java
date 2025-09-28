class chicken extends Thread{
    @Override
    public void run(){
        for(int i = 0; i < 15; i++){
            System.out.println("Курица!");
        }
        try {
            Thread.sleep(50);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
class egg extends Thread{
    @Override
    public void run(){
        for(int i =0; i<15;i++){
            System.out.println("Яйцо!");
        }try {
            Thread.sleep(50);
        }catch (InterruptedException e ){
            e.printStackTrace();
        }
    }
}
public class Main {
    public static void main(String[] args) {
        chicken chicken = new chicken();
        egg egg = new egg();
        chicken.start();
        egg.start();
        
        try {
            chicken.join();
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        if(egg.isAlive()){
            try {
                egg.join();
            }catch (InterruptedException e){
                e.printStackTrace();
            }
            System.out.println("Спор закончен. Победило яйцо");
        }
        else {
            System.out.println("Спор закончен. Победила курица");
        }
    }
}