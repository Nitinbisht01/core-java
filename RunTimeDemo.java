abstract class Device{

public abstract void turnOn();

}
class Fan extends Device{

public void turnOn()//method overriding
{
System.out.println("Fan is rotating");
}
}
class Mobile extends Device
{
public void turnOn()
{
System.out.println("Mobile is getting switched on");
}
}

class RunTimeDemo{
public static void main(String[]args)
{
/*  Mobile m=null;
m.turnOn();//compile time binding    */
Device d=null;//super class variable

Fan f=new Fan();

d=f;//Run time polymorphism
d.turnOn();


Mobile m=new Mobile();


d=m;

d.turnOn();//calls Mobile class method for it not Device as it holds the address of m which is refrence vriable of mobile
}

}