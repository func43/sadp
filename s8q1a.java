// --- State Interface ---
interface State {
    void insertCoin();
    void ejectCoin();
    void turnCrank();
    void dispense();
}

// --- Concrete States ---
class NoCoinState implements State {
    GumballMachine m;
    NoCoinState(GumballMachine m) { this.m = m; }
    public void insertCoin() { System.out.println("Coin inserted."); m.setState(m.hasCoin); }
    public void ejectCoin() { System.out.println("No coin to eject."); }
    public void turnCrank() { System.out.println("Insert a coin first."); }
    public void dispense() { System.out.println("Pay first."); }
}

class HasCoinState implements State {
    GumballMachine m;
    HasCoinState(GumballMachine m) { this.m = m; }
    public void insertCoin() { System.out.println("Coin already inserted."); }
    public void ejectCoin() { System.out.println("Coin returned."); m.setState(m.noCoin); }
    public void turnCrank() { System.out.println("Crank turned..."); m.setState(m.sold); }
    public void dispense() { System.out.println("No gumball yet."); }
}

class SoldState implements State {
    GumballMachine m;
    SoldState(GumballMachine m) { this.m = m; }
    public void insertCoin() { System.out.println("Wait, dispensing gumball."); }
    public void ejectCoin() { System.out.println("Too late."); }
    public void turnCrank() { System.out.println("Turning twice won’t help!"); }
    public void dispense() {
        m.releaseBall();
        if (m.count > 0) m.setState(m.noCoin);
        else { System.out.println("Out of gumballs!"); m.setState(m.soldOut); }
    }
}

class SoldOutState implements State {
    GumballMachine m;
    SoldOutState(GumballMachine m) { this.m = m; }
    public void insertCoin() { System.out.println("Sold out!"); }
    public void ejectCoin() { System.out.println("No coin inserted."); }
    public void turnCrank() { System.out.println("No gumballs left."); }
    public void dispense() { System.out.println("Nothing to dispense."); }
}

// --- Context Class ---
class GumballMachine {
    State soldOut, noCoin, hasCoin, sold, state;
    int count;

    GumballMachine(int count) {
        this.count = count;
        soldOut = new SoldOutState(this);
        noCoin = new NoCoinState(this);
        hasCoin = new HasCoinState(this);
        sold = new SoldState(this);
        state = count > 0 ? noCoin : soldOut;
    }

    void setState(State s) { state = s; }
    void insertCoin() { state.insertCoin(); }
    void ejectCoin() { state.ejectCoin(); }
    void turnCrank() { state.turnCrank(); state.dispense(); }
    void releaseBall() { if (count > 0) { System.out.println("A gumball rolls out!"); count--; } }

    public String toString() { return "[Balls: " + count + ", State: " + state.getClass().getSimpleName() + "]"; }
}

// --- Client ---
public class s8q1 {
    public static void main(String[] args) {
        GumballMachine g = new GumballMachine(2);

        System.out.println(g);
        g.insertCoin(); g.turnCrank();
        System.out.println(g);

        g.insertCoin(); g.ejectCoin();
        g.turnCrank(); // Should do nothing
        System.out.println(g);

        g.insertCoin(); g.turnCrank();
        System.out.println(g);
    }
}

