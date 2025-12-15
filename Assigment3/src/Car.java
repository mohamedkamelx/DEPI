public class Car {
    String brand;
    String color;
    int speed;
    Car(String brand,String color){
        this.brand=brand;
        this.color=color;
        this.speed=0;
    }
    public void start(){
        System.out.println(this.brand+" started");
    }
    public void acc(int val){
        this.speed+=val;
        System.out.println("speed now is: "+this.speed+" m/s");
    }
    public void stop(){
        System.out.println("Brand stoped");
    }
    public String toString() {
        return "Car brand is" + this.brand + ", color is" + this.color +"speed = "+this.speed+" m/s";
    }
}
