import javax.sound.sampled.*;
import java.net.URL;

public class GerenciadorAudio {

    //tocar efeitos sonoros (barulho de ponto, erro, etc.)
    public static void tocarSom(String caminhoRes) {
        try {
            URL url = GerenciadorAudio.class.getResource(caminhoRes);
            if (url != null) {
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start(); // toca apenas uma vez
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //tocar a música de fundo em loop infinito
    public static Clip tocarMusica(String caminhoRes) {
        try {
            URL url = GerenciadorAudio.class.getResource(caminhoRes);
            if (url != null) {
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.loop(Clip.LOOP_CONTINUOUSLY); // loop infinito
                clip.start();
                return clip;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
