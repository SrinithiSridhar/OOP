class Playlist {
    String name;
    int songCount;

    // Parameterized constructor
    Playlist(String name, int songCount) {
        this.name = name;
        this.songCount = songCount;
    }

    // Copy constructor
    Playlist(Playlist p) {
        this.name = p.name;
        this.songCount = p.songCount;
    }

    void display() {
        System.out.println("Playlist: " + name + ", Songs: " + songCount);
    }
}

public class Main {
    public static void main(String[] args) {
        Playlist original = new Playlist("Chill Hits", 12);
        Playlist copy = new Playlist(original); // copy constructor

        copy.songCount = 15; // modify copy

        original.display(); // unchanged
        copy.display();     // changed
    }
}


