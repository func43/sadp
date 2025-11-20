// --- Strategy Interfaces ---
interface FlyBehavior { void fly(); }
interface QuackBehavior { void quack(); }

// --- Fly Behaviors ---
class FlyWithWings implements FlyBehavior { public void fly() { System.out.println("I'm flying!"); } }
class FlyNoWay implements FlyBehavior { public void fly() { System.out.println("I can't fly."); } }
class FlyRocketPowered implements FlyBehavior { public void fly() { System.out.println("I'm flying with a rocket!"); } }

// --- Quack Behaviors ---
class Quack implements QuackBehavior { public void quack() { System.out.println("Quack!"); } }
class MuteQuack implements QuackBehavior { public void quack() { System.out.println("<< Silence >>"); } }

// --- Duck Superclass ---
abstract class Duck {
    FlyBehavior flyBehavior;
    QuackBehavior quackBehavior;

    void performFly() { flyBehavior.fly(); }
    void performQuack() { quackBehavior.quack(); }
    void setFlyBehavior(FlyBehavior fb) { flyBehavior = fb; }
    void setQuackBehavior(QuackBehavior qb) { quackBehavior = qb; }
    void swim() { System.out.println("All ducks float!"); }

    abstract void display();
}

// --- Duck Types ---
class MallardDuck extends Duck {
    MallardDuck() { flyBehavior = new FlyWithWings(); quackBehavior = new Quack(); }
    void display() { System.out.println("I'm a Mallard Duck!"); }
}

class ModelDuck extends Duck {
    ModelDuck() { flyBehavior = new FlyNoWay(); quackBehavior = new MuteQuack(); }
    void display() { System.out.println("I'm a Model Duck!"); }
}

// --- Test Program ---
public class s10q1 {
    public static void main(String[] args) {
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performFly();
        mallard.performQuack();

        System.out.println("\n--- Changing Behavior at Runtime ---");
        Duck model = new ModelDuck();
        model.display();
        model.performFly();
        model.setFlyBehavior(new FlyRocketPowered());
        model.performFly();
    }
}

