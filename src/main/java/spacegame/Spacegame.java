package spacegame;

import java.io.IOException;
/* TODO: - make attacks have duration
 *       - have attack based on weapon
 *       - stats system
 *       - powerups
 *       -
 *       -
 */

public class Spacegame {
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