interface MediaPlayer {

    void play();

    void pause();

    void stop();
}

class AudioPlayer implements MediaPlayer {

    String status = "Stopped";

    @Override
    public void play() {
        status = "Playing";
        System.out.println("Audio is playing...");
    }

    @Override
    public void pause() {
        status = "Paused";
        System.out.println("Audio is paused.");
    }

    @Override
    public void stop() {
        status = "Stopped";
        System.out.println("Audio is stopped.");
    }
}

class VideoPlayer implements MediaPlayer {

    String status = "Stopped";

    @Override
    public void play() {
        status = "Playing";
        System.out.println("Video is playing...");
    }

    @Override
    public void pause() {
        status = "Paused";
        System.out.println("Video is paused.");
    }

    @Override
    public void stop() {
        status = "Stopped";
        System.out.println("Video is stopped.");
    }
}

class OnlineStreamingPlayer implements MediaPlayer {

    String status = "Stopped";

    @Override
    public void play() {
        status = "Playing";
        System.out.println("Online streaming has started...");
    }

    @Override
    public void pause() {
        status = "Paused";
        System.out.println("Online streaming is paused.");
    }

    @Override
    public void stop() {
        status = "Stopped";
        System.out.println("Online streaming has stopped.");
    }
}

public class MediaPlayerApplication {

    public static void main(String[] args) {

        MediaPlayer audio = new AudioPlayer();
        MediaPlayer video = new VideoPlayer();
        MediaPlayer online = new OnlineStreamingPlayer();

        System.out.println("----- Audio Player -----");
        audio.play();
        audio.pause();
        audio.stop();

        System.out.println("\n----- Video Player -----");
        video.play();
        video.pause();
        video.stop();

        System.out.println("\n----- Online Streaming Player -----");
        online.play();
        online.pause();
        online.stop();
    }
}