import javax.swing.*;
import java.awt.*;

public class TelaInstrucoes extends JPanel {
    private JFrame framePrincipal;
    private Image imgFundoControles;
    private JButton btnVoltar;

    public TelaInstrucoes(JFrame frame) {
        this.framePrincipal = frame;
        this.setLayout(null); // Layout nulo para alinhar o botão na unha

        // Caminho da sua imagem atualizada (mude o nome se o arquivo for diferente)
        imgFundoControles = new ImageIcon(getClass().getResource("/res/como_jogar.png")).getImage();


        ImageIcon imgNormal = new ImageIcon(getClass().getResource("/res/btn_voltar_normal.png"));
        ImageIcon imgHover = new ImageIcon(getClass().getResource("/res/btn_voltar_hover.png"));

        // Criando o botão Voltar
        btnVoltar = new JButton(imgNormal);
        // POSICIONAMENTO: Ajuste esses números para o botão físico casar
        // perfeitamente em cima do desenho de "VOLTAR" que está na sua imagem
        btnVoltar.setBounds(970, 20, 270, 130);

        // Truque para o botão do Swing ficar invisível e o jogador clicar direto na sua arte:
        btnVoltar.setOpaque(false);
        btnVoltar.setContentAreaFilled(false);
        btnVoltar.setBorderPainted(false);
        btnVoltar.setFocusable(false);

        btnVoltar.setRolloverIcon(imgHover);

        // AÇÃO DO BOTÃO VOLTAR: Limpa tudo e joga o cara de volta pro Menu Inicial
        btnVoltar.addActionListener(e -> {
            GerenciadorAudio.tocarSom("/res/som_click.wav");
            framePrincipal.getContentPane().removeAll();
            framePrincipal.add(new MenuInicial(framePrincipal));
            framePrincipal.revalidate();
            framePrincipal.repaint();
        });

        this.add(btnVoltar);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Renderiza a imagem cobrindo todo o tamanho do painel
        if (imgFundoControles != null) {
            g.drawImage(imgFundoControles, 0, 0, getWidth(), getHeight(), this);
        }
    }
}