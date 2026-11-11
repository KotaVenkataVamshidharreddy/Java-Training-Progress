interface PlayableAction {
    void play();
}

public class Playable implements PlayableAction {
    @Override
    public void play() {
        System.out.println("Playing the selected track.");
    }

    public static void main(String[] args) {
        Playable player = new Playable();
        player.play();
    }
}
