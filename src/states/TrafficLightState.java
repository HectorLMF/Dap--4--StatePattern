package states;

import core.TrafficLightContext;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public abstract class TrafficLightState {
    protected int duration;
    protected int pulseDuration;
    protected int activeLightIndex;
    protected String soundEffectRoute;
    protected TrafficLightState nextState;

    protected TrafficLightState(int duration, int pulseDuration, int activeLightIndex, String soundEffectRoute, TrafficLightState nextState) {
        this.duration = duration;
        this.pulseDuration = pulseDuration;
        this.activeLightIndex = activeLightIndex;
        this.soundEffectRoute = soundEffectRoute;
        this.nextState = nextState;
    }

    public void setNextState(TrafficLightState nextState) {
        this.nextState = nextState;
    }

    public TrafficLightState getNextState() {
        return nextState;
    }

    public int getDuration() {
        return duration;
    }

    public int getPulseDuration() {
        return pulseDuration;
    }

    public int getActiveLightIndex() {
        return activeLightIndex;
    }

    public String getSoundEffectRoute() {
        return soundEffectRoute;
    }

    /**
     * Reproduce el sonido solo durante la duración indicada (en ms).
     */
    public void play(int durationMs) {
        if (soundEffectRoute != null) {
            try {
                File soundFile = new File(soundEffectRoute);
                if (soundFile.exists()) {
                    AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);
                    Clip clip = AudioSystem.getClip();
                    clip.open(audioIn);
                    clip.loop(Clip.LOOP_CONTINUOUSLY);
                    clip.start();
                    Thread.sleep(durationMs);
                    clip.stop();
                    clip.close();
                    audioIn.close();
                } else {
                    java.awt.Toolkit.getDefaultToolkit().beep();
                    Thread.sleep(durationMs);
                }
            } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
                java.awt.Toolkit.getDefaultToolkit().beep();
                try { Thread.sleep(durationMs); } catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
            }
        } else {
            java.awt.Toolkit.getDefaultToolkit().beep();
            try { Thread.sleep(durationMs); } catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
        }
    }

    public abstract void onNext(TrafficLightContext context);
}
