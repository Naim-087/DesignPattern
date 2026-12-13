
package structural.facade;

// Step 1: Create subsystem classes

// Subsystem 1: Television
class Television {

    public void on() {
        System.out.println("Turn on the television");
    }

    public void off() {
        System.out.println("Turn off the TV");
    }
}

// Subsystem 2: Sound System
class SoundSystem {

    public void on() {
        System.out.println("Sound system is on...");
    }

    public void control() {
        System.out.println("Keep the sound medium");
    }

    public void off() {
        System.out.println("Turn off the sound");
    }
}

// Subsystem 3: Media Player
class MediaPlayer {

    public void on() {
        System.out.println("Media player is on...");
    }

    public void play() {
        System.out.println("Play movie...");
    }

    public void off() {
        System.out.println("Turn off the media player");
    }
}

// Step 2: Create the Facade class

class HomeTheatre {

    private final Television television;
    private final SoundSystem soundSystem;
    private final MediaPlayer mediaPlayer;

    public HomeTheatre(
            Television television,
            SoundSystem soundSystem,
            MediaPlayer mediaPlayer) {

        this.television = television;
        this.soundSystem = soundSystem;
        this.mediaPlayer = mediaPlayer;
    }

    // Simplified method to watch a movie
    public void watchMovie() {

        System.out.println("Preparing home theatre...");

        television.on();
        soundSystem.on();
        soundSystem.control();
        mediaPlayer.on();
        mediaPlayer.play();
    }

    // Simplified method to end a movie
    public void endMovie() {

        System.out.println("Shutting down home theatre...");

        mediaPlayer.off();
        soundSystem.off();
        television.off();
    }
}

// Step 3: Client class

public class home {

    public static void main(String[] args) {

        Television tv = new Television();
        SoundSystem sound = new SoundSystem();
        MediaPlayer media = new MediaPlayer();

        // Create Facade object
        HomeTheatre homeTheatre =
                new HomeTheatre(tv, sound, media);

        // Client uses simplified methods
        homeTheatre.watchMovie();

        System.out.println("----------------------");

        homeTheatre.endMovie();
    }
}
