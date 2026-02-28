abstract class MediaItem {
    protected String title;
    protected int duration;
    protected String artist;

    public MediaItem(String title, int duration, String artist) {
        this.title = title;
        this.duration = duration;
        this.artist = artist;
    }

    public abstract void play();
    public abstract String getMediaType();

    public String getDurationFormatted() {
        int minutes = duration / 60;
        int seconds = duration % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Artist: " + artist);
        System.out.println("Duration: " + getDurationFormatted());
    }
}

class Song extends MediaItem {
    private String album;
    private String genre;
    private String lyrics;

    public Song(String title, int duration, String artist, String album, String genre, String lyrics) {
        super(title, duration, artist);
        this.album = album;
        this.genre = genre;
        this.lyrics = lyrics;
    }

    @Override
    public void play() {
        System.out.println("Playing song: " + title + " by " + artist);
    }

    @Override
    public String getMediaType() {
        return "Audio";
    }

    public void showLyrics() {
        System.out.println("Lyrics: " + lyrics);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Album: " + album);
        System.out.println("Genre: " + genre);
    }
}

class Video extends MediaItem {
    private String resolution;
    private String director;

    public Video(String title, int duration, String artist, String resolution, String director) {
        super(title, duration, artist);
        this.resolution = resolution;
        this.director = director;
    }

    @Override
    public void play() {
        System.out.println("Playing video: " + title + " in " + resolution);
    }

    @Override
    public String getMediaType() {
        return "Video";
    }

    public void setResolution(String res) {
        this.resolution = res;
    }

    public void showCredits() {
        System.out.println("Director: " + director + ", Artist: " + artist);
    }
}

class Podcast extends MediaItem {
    private String host;
    private int episodeNumber;
    private String topic;

    public Podcast(String title, int duration, String artist, String host, int episodeNumber, String topic) {
        super(title, duration, artist);
        this.host = host;
        this.episodeNumber = episodeNumber;
        this.topic = topic;
    }

    @Override
    public void play() {
        System.out.println("Playing podcast: " + title + " - Episode " + episodeNumber);
    }

    @Override
    public String getMediaType() {
        return "Podcast";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Host: " + host + ", Topic: " + topic);
    }
}

abstract class Playlist {
    protected String name;
    protected MediaItem[] mediaItems;
    protected int itemCount;

    public Playlist(String name, int capacity) {
        this.name = name;
        this.mediaItems = new MediaItem[capacity];
        this.itemCount = 0;
    }

    public void addItem(MediaItem item) {
        if (itemCount < mediaItems.length) {
            mediaItems[itemCount++] = item;
        }
    }

    public abstract void shuffle();

    public void playAll() {
        for (int i = 0; i < itemCount; i++) {
            mediaItems[i].play();
        }
    }

    public int getTotalDuration() {
        int total = 0;
        for (int i = 0; i < itemCount; i++) {
            total += mediaItems[i].duration;
        }
        return total;
    }
}

class MusicPlaylist extends Playlist {
    public MusicPlaylist(String name, int capacity) {
        super(name, capacity);
    }

    @Override
    public void shuffle() {
        System.out.println("Shuffling music playlist: " + name);
    }
}

public class Exercise14_AbstractClass {
    public static void main(String[] args) {
        System.out.println("=== MEDIA PLAYER SYSTEM TEST ===\n");

        Song s1 = new Song("Jeje", 210, "Diamond", "Single", "Bongo", "Lyrics...");
        Video v1 = new Video("Java Tutorial", 3600, "Teacher", "1080p", "Zanzibar Devs");

        s1.play();
        v1.play();

        System.out.println("\nPlaylist Testing:");
        MusicPlaylist myHits = new MusicPlaylist("Zanzibar Hits", 10);
        myHits.addItem(s1);
        System.out.println("Total Time: " + myHits.getTotalDuration() + " seconds");

        System.out.println("\n=== END OF TEST ===");
    }
}