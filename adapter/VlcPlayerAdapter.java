package adapter;

// Adapter: makes LegacyVlcPlayer usable through the MediaPlayer interface (object adapter via composition).
public class VlcPlayerAdapter implements MediaPlayer {
    private static final int DEFAULT_VOLUME = 50;

    private final LegacyVlcPlayer vlcPlayer;

    public VlcPlayerAdapter(LegacyVlcPlayer vlcPlayer) {
        this.vlcPlayer = vlcPlayer;
    }

    @Override
    public void play(String fileName) {
        // Translate the call: play(name) -> playVlcFile(path, volume)
        vlcPlayer.playVlcFile("/media/" + fileName, DEFAULT_VOLUME);
    }
}
