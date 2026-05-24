import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        JFrame janela = new JFrame("RECYCLE RUSH");
        janela.setSize(1280, 720);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setResizable(false);

        MenuInicial menu = new MenuInicial(janela);
        janela.add(menu);

        janela.setVisible(true);
    }
}

