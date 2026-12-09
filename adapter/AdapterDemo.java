package adapter;

public class AdapterDemo {
    public static void main(String[] args) {
        // The client only knows the MediaPlayer interface.
        MediaPlayer mp3 = new Mp3Player();
        MediaPlayer vlc = new VlcPlayerAdapter(new LegacyVlcPlayer());

        playAll(mp3, "song.mp3");
        playAll(vlc, "movie.vlc");
    }

    private static void playAll(MediaPlayer player, String fileName) {
        player.play(fileName);
    }
}
