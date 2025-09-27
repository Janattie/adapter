// Client
public class Main {
    public static void main(String[] args) {
        AudioPlayer audioPlayer = new AudioPlayer();

        audioPlayer.play("mp3", "song1.mp3");
        audioPlayer.play("mp4", "video1.mp4"); // Adapter allows mp4 to play
        audioPlayer.play("vlc", "movie1.vlc"); // Adapter allows vlc to play
        audioPlayer.play("avi", "movie2.avi"); // Not supported
    }
}
