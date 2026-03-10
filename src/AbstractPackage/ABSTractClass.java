package AbstractPackage;

abstract class Vehicle
{
    abstract void start();
    abstract void stop();
}

class Car extends Vehicle
{
    void start()
    {
        System.out.println("Car starts with a key");
    }

    void stop()
    {
        System.out.println("Car stops with brakes");
    }
}

