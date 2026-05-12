package view;


import javax.sound.sampled.*;
import java.net.URL;
import java.util.Objects;

public class SoundEffect {

    public void playSound(String fileName) {

        // Important: start with "/" so it loads from the root of resources
        try {
            // System.out.println("trying to play: /sounds/sfx/" + fileName );
            URL url = getClass().getResource("/sounds/sfx/" + fileName);

            if (url == null) {
                // Try alternative
                url = getClass().getClassLoader().getResource(fileName);
                System.out.println("ClassLoader result: " + url);
            }

            if (url == null) {
                //xSystem.err.println("Sound not found: " + fileName);
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);
            Clip clip = AudioSystem.getClip();

            clip.open(audioStream);
            clip.start();               // plays in background (non-blocking)
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.drain();
                    clip.stop();
                    clip.close();
                    clip.flush();
                    // Perform cleanup here
                } else if (event.getType() == LineEvent.Type.START) {
                    FloatControl gainControl =
                            (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                    gainControl.setValue(-35.0f);


                }
            });

        } catch (Exception e) {
            System.err.println("Failed to play sound: " + fileName);
            e.printStackTrace();
        }
    }


    public void playUpgradeSound() {
        playSound("powerUp1.wav");
    }


    public void playVictorySound() {
        playSound("win-sound2.wav");
    }


}
