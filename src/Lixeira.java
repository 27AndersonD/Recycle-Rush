import java.awt.*;
import javax.swing.ImageIcon;

public class Lixeira extends Entidade {
    private String tipoAtual = "Plastico";
    private Image imgPlastico, imgMetal, imgPapel, imgVidro;
    private int velX = 0;

    public Lixeira(int x, int y) {
        super(x, y, 150, 150); //tamanho da lixeira
        imgPlastico = new ImageIcon(getClass().getResource("/res/lixeira_vermelha.png")).getImage();
        imgMetal = new ImageIcon(getClass().getResource("/res/lixeira_amarela.png")).getImage();
        imgPapel = new ImageIcon(getClass().getResource("/res/lixeira_azul.png")).getImage();
        imgVidro = new ImageIcon(getClass().getResource("/res/lixeira_verde.png")).getImage();
    }

    public void setVelX(int v) {
        this.velX = v;
    }

    //metodo de movimento
    public void atualizar() {
        this.x += velX;
        if (this.x < 0) this.x = 0;
        if (this.x > 1280 - largura) this.x = 1280 - largura;
    }

    //trocar o tipo (chamado pela TelaJogo)
    public void setTipo(String novoTipo) {
        this.tipoAtual = novoTipo;
    }

    public String getTipoAtual() {
        return tipoAtual;
    }

    public void mover(int dx) {
        this.x += dx;
        //logica para não sair da tela
        if (this.x < 0) this.x = 0;
        if (this.x > 1280) this.x = 1280;
    }

    @Override
    public void desenhar(Graphics g) {
        Image imgExibir = imgPlastico; //padrão

        if (tipoAtual.equals("Metal")) imgExibir = imgMetal;
        else if (tipoAtual.equals("Papel")) imgExibir = imgPapel;
        else if (tipoAtual.equals("Vidro")) imgExibir = imgVidro;

        g.drawImage(imgExibir, x, y, largura, altura, null);
    }
}