public abstract class Vehicle {
String make;
int speed;
public Vehicle(String make, int speed){
  this.make=make;
  this.speed=speed;
}
abstract String accelerate();
abstract String stop();
abstract String gas();
}
interface Automobile{
  String color="Black";
   String prepare();
}
class Motorcycle extends Vehicle{
Motorcycle(String make, int speed){super(make, speed);}
String accelerate(){
  String a;
  a="To accelerate the vehicle press the left peddle";
  System.out.println(a);
  return a;
  }
  String stop(){
    String a;
    a="To stop the  press the right peddle";
    System.out.println(a);
    return a;
  }
  String gas(){
    String a;
    a="To check the gas levels look at the meter closet to you";
    System.out.println(a);
    return a;
  }
}
class Bus extends Vehicle{
  Bus(String make, int speed){
    super(make, speed);
  }
String accelerate(){
  String a;
  a="To accelerate the vehicle press the left peddle";
  System.out.println(a);
  return a;
  }
  String stop(){
    String a;
    a="To stop the  press the right peddle";
    System.out.println(a);
    return a;
  }
  String gas(){
    String a;
    a="To check the gas levels look at the meter closet to you";
    System.out.println(a);
    return a;
  }
}
class Sedan extends Vehicle implements Automobile{
  Sedan(String make, int speed ){
    super(make, speed);
  }
  String accelerate(){
  String a;
  a="To accelerate the vehicle press the left peddle";
  System.out.println(a);
  return a;
  }
  String stop(){
    String a;
    a="To stop the  press the right peddle";
    System.out.println(a);
    return a;
  }
  String gas(){
    String a;
    a="To check the gas levels look at the meter closet to you";
    System.out.println(a);
    return a;
  }
  public String prepare(){
    String a;
    a="your" + color +"Sedan is ready";
    System.out.println(a);
    return a;
  }
  class SportsCar extends Vehicle implements Automobile{
    SportsCar(String make, int speed){
      super(make, speed);
    }
    String accelerate(){
  String a;
  a="To accelerate the vehicle press the left peddle";
  System.out.println(a);
  return a;
  }
  String stop(){
    String a;
    a="To stop the  press the right peddle";
    System.out.println(a);
    return a;
  }
  String gas(){
    String a;
    a="To check the gas levels look at the meter closet to you";
    System.out.println(a);
    return a;
  }
  public String prepare(){
    String a;
    a="your" + color +"Sedan is ready";
    System.out.println(a);
    return a;
  }
  }

}
class Main{
  public static void main(String[] args){
    Sedan Sedanone= new Sedan("mbio", 450);
    Sedanone.accelerate();
  }
}


