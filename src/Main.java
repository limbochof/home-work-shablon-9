
import java.util.ArrayList;
import java.util.List;

class TV {
    public void on() { System.out.println("TV: On"); }
    public void off() { System.out.println("TV: Off"); }
    public void setChannel(int channel) { System.out.println("TV: Channel " + channel); }
}

class AudioSystem {
    public void on() { System.out.println("Audio: On"); }
    public void off() { System.out.println("Audio: Off"); }
    public void setVolume(int level) { System.out.println("Audio: Volume " + level); }
}

class DVDPlayer {
    public void play() { System.out.println("DVD: Playing"); }
    public void pause() { System.out.println("DVD: Paused"); }
    public void stop() { System.out.println("DVD: Stopped"); }
}

class GameConsole {
    public void on() { System.out.println("Console: On"); }
    public void startGame(String game) { System.out.println("Console: Starting " + game); }
}

class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audio;
    private DVDPlayer dvd;
    private GameConsole console;

    public HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole console) {
        this.tv = tv;
        this.audio = audio;
        this.dvd = dvd;
        this.console = console;
    }

    public void watchMovie() {
        System.out.println("\n--- Mode: Movie ---");
        tv.on();
        audio.on();
        audio.setVolume(20);
        dvd.play();
    }

    public void playGame(String gameName) {
        System.out.println("\n--- Mode: Game ---");
        tv.on();
        console.on();
        console.startGame(gameName);
    }

    public void listenToMusic() {
        System.out.println("\n--- Mode: Music ---");
        tv.on();
        tv.setChannel(10);
        audio.on();
        audio.setVolume(15);
    }

    public void setVolume(int level) {
        audio.setVolume(level);
    }

    public void turnOff() {
        System.out.println("\n--- System Off ---");
        tv.off();
        audio.off();
        dvd.stop();
    }
}

interface FileSystemComponent {
    void display(String indent);
    int getSize();
    String getName();
}

class File implements FileSystemComponent {
    private String name;
    private int size;

    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "File: " + name + " (" + size + " KB)");
    }

    @Override
    public int getSize() { return size; }

    @Override
    public String getName() { return name; }
}

class Directory implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> components = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    public void add(FileSystemComponent component) {
        if (!components.contains(component)) {
            components.add(component);
        } else {
            System.out.println("Error: " + component.getName() + " already exists.");
        }
    }

    public void remove(FileSystemComponent component) {
        if (components.contains(component)) {
            components.remove(component);
        } else {
            System.out.println("Error: " + component.getName() + " not found.");
        }
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Directory: [" + name + "]");
        for (FileSystemComponent component : components) {
            component.display(indent + "  ");
        }
    }

    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileSystemComponent component : components) {
            totalSize += component.getSize();
        }
        return totalSize;
    }

    @Override
    public String getName() { return name; }
}

public class Main {
    public static void main(String[] args) {
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(new TV(), new AudioSystem(), new DVDPlayer(), new GameConsole());
        homeTheater.watchMovie();
        homeTheater.playGame("Minecraft");
        homeTheater.turnOff();

        System.out.println("\n" + "=".repeat(20) + "\n");

        Directory root = new Directory("Root");
        Directory data = new Directory("Data");
        File file1 = new File("Test.txt", 100);
        File file2 = new File("Image.png", 500);

        root.add(data);
        data.add(file1);
        data.add(file2);

        root.display("");
        System.out.println("Total size: " + root.getSize() + " KB");
    }
}