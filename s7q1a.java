// Command Interface
interface Command {
    void execute();
    void undo();
}

// Receiver
class CeilingFan {
    static final int HIGH = 3, MEDIUM = 2, LOW = 1, OFF = 0;
    private String location;
    private int speed = OFF;

    CeilingFan(String loc) { location = loc; }

    void high() { speed = HIGH; System.out.println(location + " fan on HIGH"); }
    void medium() { speed = MEDIUM; System.out.println(location + " fan on MEDIUM"); }
    void off() { speed = OFF; System.out.println(location + " fan OFF"); }
    int getSpeed() { return speed; }
}

// Concrete Commands
class FanHighCommand implements Command {
    CeilingFan fan; int prev;
    FanHighCommand(CeilingFan f) { fan = f; }
    public void execute() { prev = fan.getSpeed(); fan.high(); }
    public void undo() { restore(); }
    void restore() {
        if (prev == CeilingFan.HIGH) fan.high();
        else if (prev == CeilingFan.MEDIUM) fan.medium();
        else fan.off();
    }
}

class FanOffCommand implements Command {
    CeilingFan fan; int prev;
    FanOffCommand(CeilingFan f) { fan = f; }
    public void execute() { prev = fan.getSpeed(); fan.off(); }
    public void undo() {
        if (prev == CeilingFan.HIGH) fan.high();
        else if (prev == CeilingFan.MEDIUM) fan.medium();
        else fan.off();
    }
}

// Invoker
class Remote {
    Command cmd, undo;
    void setCommand(Command c) { cmd = c; }
    void press() { cmd.execute(); undo = cmd; }
    void undo() { if (undo != null) { System.out.println("Undoing..."); undo.undo(); } }
}

// Client
public class s7q1 {
    public static void main(String[] args) {
        CeilingFan fan = new CeilingFan("Living Room");
        Remote remote = new Remote();

        Command fanHigh = new FanHighCommand(fan);
        Command fanOff = new FanOffCommand(fan);

        remote.setCommand(fanHigh); remote.press();
        remote.setCommand(fanOff); remote.press();
        remote.undo(); // Restores previous speed
    }
}

