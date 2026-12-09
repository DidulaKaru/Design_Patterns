package adapter;

// Adaptee: an existing class with an incompatible interface (we can't or don't want to change it).
public class LegacyVlcPlayer {
    public void playVlcFile(String path, int volume) {
        System.out.println("  [LegacyVlcPlayer] Playing VLC file '" + path + "' at volume " + volume);
    }
}
