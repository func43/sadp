// --- Command Interface ---
interface Command {
    void execute();
}

// --- Receiver Class ---
class Light {
    public void on() {
        System.out.println("Light is ON");
    }

    public void off() {
        System.out.println("Light is OFF");
    }
}

// --- Concrete Command Classes ---
class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }
}

class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.off();
    }
}

// --- Invoker Class ---
class RemoteControl {
    private Command command;

    // Set which command to use
    public void setCommand(Command command) {
        this.command = command;
    }

    // Execute the command (like pressing a button)
    public void pressButton() {
        if (command != null) {
            command.execute();
        } else {
            System.out.println("No command assigned!");
        }
    }
}

// --- Client (Test Program) ---
public class s6q1 {
    public static void main(String[] args) {
        // Receiver
        Light livingRoomLight = new Light();

        // Commands
        Command lightOn = new LightOnCommand(livingRoomLight);
        Command lightOff = new LightOffCommand(livingRoomLight);

        // Invoker
        RemoteControl remote = new RemoteControl();

        // Turn light ON
        remote.setCommand(lightOn);
        remote.pressButton();

        // Turn light OFF
        remote.setCommand(lightOff);
        remote.pressButton();
    }
}

