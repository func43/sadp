// Command Interface
interface Command {
    void execute();
}

// Receivers
class Light {
    void on() { System.out.println("Light is ON"); }
    void off() { System.out.println("Light is OFF"); }
}

class GarageDoor {
    void up() { System.out.println("Garage Door is OPEN"); }
}

class Stereo {
    void on() { System.out.println("Stereo is ON"); }
    void setCD() { System.out.println("Stereo set for CD"); }
    void setVolume(int v) { System.out.println("Volume set to " + v); }
}

// Concrete Commands
class LightOnCommand implements Command {
    Light light;
    LightOnCommand(Light l) { light = l; }
    public void execute() { light.on(); }
}

class LightOffCommand implements Command {
    Light light;
    LightOffCommand(Light l) { light = l; }
    public void execute() { light.off(); }
}

class GarageDoorUpCommand implements Command {
    GarageDoor door;
    GarageDoorUpCommand(GarageDoor d) { door = d; }
    public void execute() { door.up(); }
}

class StereoOnWithCDCommand implements Command {
    Stereo stereo;
    StereoOnWithCDCommand(Stereo s) { stereo = s; }
    public void execute() {
        stereo.on(); stereo.setCD(); stereo.setVolume(10);
    }
}

// Invoker
class RemoteControl {
    Command slot;
    void setCommand(Command c) { slot = c; }
    void pressButton() { slot.execute(); }
}

// Client
public class s14q1 {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();
        Light light = new Light();
        GarageDoor door = new GarageDoor();
        Stereo stereo = new Stereo();

        System.out.println("---- Command Pattern Demo ----");
        remote.setCommand(new LightOnCommand(light)); remote.pressButton();
        remote.setCommand(new LightOffCommand(light)); remote.pressButton();
        remote.setCommand(new GarageDoorUpCommand(door)); remote.pressButton();
        remote.setCommand(new StereoOnWithCDCommand(stereo)); remote.pressButton();
    }
}

