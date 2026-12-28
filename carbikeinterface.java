interface GPS {
    void navigate();
}

interface MusicPlayer {
    void playMusic();
}

class Car implements GPS, MusicPlayer {
    public void navigate() {
        System.out.println("GPS Navigation started.");
    }

    public void playMusic() {
        System.out.println("Music started.");
    }
}

public class carbikeinterface {
    public static void main(String[] args) {
        Car obj = new Car();
        obj.navigate();
        obj.playMusic();
    }
}