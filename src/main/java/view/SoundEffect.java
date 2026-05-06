package view;


import javax.sound.sampled.*;
import java.net.URL;
import java.util.Objects;

public class SoundEffect {

    public void playSound(String resourcePath) {

        // Important: start with "/" so it loads from the root of resources
        try {

            URL url = getClass().getResource("/" + resourcePath);

            if (url == null) {
                // Try alternative
                url = getClass().getClassLoader().getResource(resourcePath);
                System.out.println("ClassLoader result: " + url);
            }

            if (url == null) {
                System.err.println("Sound not found: " + resourcePath);
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            FloatControl gainControl =
                    (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            gainControl.setValue(-20.0f);
            clip.start();               // plays in background (non-blocking)

            // Optional: close resources properly when done
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                    try {
                        audioStream.close();
                    } catch (Exception ignored) {
                    }
                }
            });

        } catch (Exception e) {
            System.err.println("Failed to play sound: " + resourcePath);
            e.printStackTrace();
        }
    }

    public void playHitSound() {
        playSound("sounds/sfx/hitHurt2.wav");
    }

    public void playUpgradeSound() {
        playSound("sounds/sfx/powerUp1.wav");
    }


    public void playLaserSound() {
        playSound("sounds/sfx/laser1.wav");
    }

    public void playVictorySound() {
        playSound("sounds/sfx/win-sound2.wav");
    }


}
