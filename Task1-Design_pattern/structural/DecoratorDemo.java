interface Video {
    String play();
}

class BasicVideo implements Video {
    public String play() { return "Playing basic video"; }
}

class SubtitlesDecorator implements Video {
    private Video video;
    public SubtitlesDecorator(Video video) { this.video = video; }
    public String play() { return video.play() + " with Subtitles"; }
}

class UltraHDDecorator implements Video {
    private Video video;
    public UltraHDDecorator(Video video) { this.video = video; }
    public String play() { return video.play() + " in Ultra HD"; }
}

public class DecoratorDemo {
    public static void main(String[] args) {
        Video v1 = new UltraHDDecorator(new SubtitlesDecorator(new BasicVideo()));
        System.out.println(v1.play());
    }
}
