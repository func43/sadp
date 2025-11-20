// Subsystem classes
class Amplifier {
    void on() { System.out.println("Amplifier ON"); }
    void off() { System.out.println("Amplifier OFF"); }
    void setVolume(int level) { System.out.println("Volume: " + level); }
}

class DVDPlayer {
    void on() { System.out.println("DVD Player ON"); }
    void off() { System.out.println("DVD Player OFF"); }
    void play(String movie) { System.out.println("Playing: " + movie); }
}

class Projector {
    void on() { System.out.println("Projector ON (Widescreen mode)"); }
    void off() { System.out.println("Projector OFF"); }
}

class TheaterLights {
    void dim(int level) { System.out.println("Lights dimmed to " + level + "%"); }
    void on() { System.out.println("Lights ON"); }
}

class Screen {
    void down() { System.out.println("Screen DOWN"); }
    void up() { System.out.println("Screen UP"); }
}

// Facade class
class HomeTheaterFacade {
    private Amplifier amp;
    private DVDPlayer dvd;
    private Projector projector;
    private TheaterLights lights;
    private Screen screen;

    HomeTheaterFacade(Amplifier a, DVDPlayer d, Projector p, TheaterLights l, Screen s) {
        this.amp = a; this.dvd = d; this.projector = p; this.lights = l; this.screen = s;
    }

    void watchMovie(String movie) {
        System.out.println("\n--- Starting Movie Night ---");
        lights.dim(10);
        screen.down();
        projector.on();
        amp.on();
        amp.setVolume(5);
        dvd.on();
        dvd.play(movie);
    }

    void endMovie() {
        System.out.println("\n--- Shutting Down Theater ---");
        lights.on();
        screen.up();
        projector.off();
        amp.off();
        dvd.off();
    }
}

// Client class
public class s15q1 {
    public static void main(String[] args) {
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(
            new Amplifier(), new DVDPlayer(), new Projector(), new TheaterLights(), new Screen()
        );

        homeTheater.watchMovie("Avengers: Endgame");
        homeTheater.endMovie();
    }
}

