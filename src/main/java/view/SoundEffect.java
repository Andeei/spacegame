package view;


import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;

public class SoundEffect {


    public void playSound(String resourcePath) {

        // Make sure the path starts with "/" so it's absolute from the classpath root
        if (!resourcePath.startsWith("/")) {
            resourcePath = "/" + resourcePath;
        }

        try {
            // resourcePath should be something like "/sounds/sfx/hitHurt1.wav"
            java.io.InputStream is = getClass().getResourceAsStream(resourcePath);

            if (is == null) {
                System.err.println("Sound file not found: " + resourcePath);
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(is);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();               // plays in background (non-blocking)

            // Optional: close resources properly when done
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                    try { audioStream.close(); } catch (Exception ignored) {}
                }
            });

        } catch (Exception e) {
            System.err.println("Failed to play sound: " + resourcePath);
            e.printStackTrace();
        }
    }
    public void playHitSound() {
        playSound("sounds/sfx/hitHurt1.wav");
    }

    public void playLaserSound() {
        playSound("sounds/sfx/laser1.wav");
    }

    public void playVictorySound() {
        playSound("sounds/sfx/win-sound2.wav");
    }

}
