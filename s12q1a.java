interface Car { void assemble(); }

class BasicCar implements Car {
    public void assemble() { System.out.print("Basic Car"); }
}

class CarDecorator implements Car {
    protected Car car;
    CarDecorator(Car c) { car = c; }
    public void assemble() { car.assemble(); }
}

class SportsCar extends CarDecorator {
    SportsCar(Car c) { super(c); }
    public void assemble() { super.assemble(); System.out.print(" + Sports Car"); }
}

class LuxuryCar extends CarDecorator {
    LuxuryCar(Car c) { super(c); }
    public void assemble() { super.assemble(); System.out.print(" + Luxury Car"); }
}

public class s12q1 {
    public static void main(String[] args) {
        System.out.print("Sports Car: ");
        new SportsCar(new BasicCar()).assemble();

        System.out.print("\nLuxury Car: ");
        new LuxuryCar(new BasicCar()).assemble();

        System.out.print("\nSports + Luxury Car: ");
        new SportsCar(new LuxuryCar(new BasicCar())).assemble();
    }
}

