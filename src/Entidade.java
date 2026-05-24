import java.awt.Graphics;

public abstract class Entidade {
    protected int x, y, largura, altura;

    public Entidade(int x, int y, int largura, int altura) {
            this.x = x;
            this.y = y;
            this.largura = largura;
            this.altura = altura;
    }
    public abstract void desenhar(Graphics g);

    public boolean colideCom(Entidade outra) {
        return x < outra.x + outra.largura && x + largura > outra.x &&
                y < outra.y + outra.altura && y + altura > outra.y;
    }
    public int getY() {
        return this.y;
    }
}
