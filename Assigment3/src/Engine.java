public class Engine {
    boolean IsRunning;
    Engine(){
        this.IsRunning=false;
    }
    public void startEngine(){
        this.IsRunning=true;
        System.out.println("Engine started");
    }
    public void stopEngine(){
        this.IsRunning=false;
        System.out.println("Engine stoped");
    }
}
