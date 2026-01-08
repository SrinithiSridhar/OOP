// First interface
interface Camera {
    void takePhoto();
}

// Second interface
interface MusicPlayer {
    void playMusic();
}

// Subclass implementing both interfaces
class Smartphone implements Camera, MusicPlayer {
    
    // Implementing Camera interface method
    public void takePhoto() {
        System.out.println("Photo clicked!");
    }
    
    // Implementing MusicPlayer interface method
    public void playMusic() {
        System.out.println("Playing music!");
    }
}

public class Main{
    public static void main(String[] args) {
        Smartphone phone = new Smartphone();
        phone.takePhoto();   // Output: Photo clicked!
        phone.playMusic();   // Output: Playing music!
    }
}
