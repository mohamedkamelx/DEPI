import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Engine e=new Engine();
        DashBoard d=new DashBoard();   



        System.out.println("enter number of cars");
        Scanner s=new Scanner(System.in);
        int count = s.nextInt();
        Garage g=new Garage("جراج الحج محمد", count);

        for(int i =0;i<count;i++){
            System.out.println("enter car's brand");
            String b = s.nextLine();
            System.out.println("enter car's color");
            String c = s.nextLine();

            Car car=new Car(b, c);
            car.start();
            e.startEngine();

            System.out.println("enter car's speed");
            int speed = s.nextInt();
            car.acc(speed);

            g.addCar(car);

            d.showSpeed(car);
            d.showEngine(e);
            
            car.stop();
            e.stopEngine();
        }
        g.showCars();
        s.close();
        
    }
}
