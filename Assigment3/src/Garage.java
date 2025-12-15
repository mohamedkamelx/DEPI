public class Garage {
    String name;
    Car[] cars;
    int count;
    Garage(String name,int size){
        this.cars = new Car[size];
        this.name=name;
        this.count=0;
    }
    public void addCar(Car c){
        if(this.count>=this.cars.length){
            System.out.println("Garage is full");
            return;
        }else{
            this.cars[this.count]=c;
            this.count++;
        }
    }
    public void showCars(){
        for(int i=0;i<this.count;i++){
            System.out.printf("Car nomber (%d)",(i+1));
            System.out.println(this.cars[i]);
        }
    }
}
