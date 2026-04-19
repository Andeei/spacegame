package spacegame;

import java.io.IOException;
/* TODO: - get undo working
 *       -
 *       -
 *       -
 *
 */

public class NSpacegame {
    // fancy new JDK 25 main
    void main() {

        // just call the game engine
        try {
            GameEngine.INSTANCE.run();
        } catch ( IOException e ) {
            throw new RuntimeException( e );
        }
    }
}