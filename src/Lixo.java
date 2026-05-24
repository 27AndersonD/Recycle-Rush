import java.awt.Graphics;
import javax.swing.ImageIcon;
import java.util.Random;
import java.awt.Image;


public class Lixo extends Entidade {
    private int velocidade;
    private String tipo;
    private Image imagem;

    public Lixo(int larguraTela, String caminhoImagem, String tipo) {

        //nasce em X aleatório, Y no topo (-50 para vir de fora da tela)
        super(new Random().nextInt(larguraTela - 50), -20, 80, 80);
        this.tipo = tipo;
        this.velocidade = new Random().nextInt(3) + 3;
        this.imagem = new ImageIcon(getClass().getResource(caminhoImagem)).getImage();

    }

    public String getTipo() {
        return this.tipo;
    }

    public void cair() {
        this.y += velocidade;
    }

    @Override
    public void desenhar(Graphics g) {
        g.drawImage(imagem, x, y, largura, altura, null);
    }

    public boolean saiuDaTela(int alturaTela) {
        return this.y > alturaTela;
    }
}
