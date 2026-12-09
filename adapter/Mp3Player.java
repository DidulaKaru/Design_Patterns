package adapter;

// A normal player that already implements the Target interface.
public class Mp3Player implements MediaPlayer {
    @Override
    public void play(String fileName) {
        System.out.println("  [Mp3Player] Playing MP3 file '" + fileName + "'");
    }
}
