package spacegame;

import java.io.IOException;

public class Spacegame {
    // fancy new JDK 25 main
    void main() {

        // just call the game engine
        try {
            GameEngine.INSTANCE.run();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
