import javax.swing.*;
import java.awt.*;


    public class MenuInicial extends JPanel {
        private Image imgMenu;
        private JButton btnJogar;
        private JButton btnComoJogar;

        public MenuInicial(JFrame frame) {
            setLayout(null);
            imgMenu = new ImageIcon(getClass().getResource("/res/Imagem_Menu.png")).getImage();

            ImageIcon jogarNormal = new ImageIcon(getClass().getResource("/res/btn_jogar_normal.png"));
            ImageIcon jogarHover = new ImageIcon(getClass().getResource("/res/btn_jogar_hover.png"));

            btnJogar = new JButton(jogarNormal);
            btnJogar.setBounds(500, 360, 270, 130);

            btnJogar.setBorderPainted(false);
            btnJogar.setContentAreaFilled(false);
            btnJogar.setFocusable(false);
            btnJogar.setOpaque(false);

            btnJogar.setRolloverIcon(jogarHover);

            btnJogar.addActionListener(e -> {
                GerenciadorAudio.tocarSom("/res/som_click.wav");
                frame.getContentPane().removeAll(); //remove o Menu
                frame.add(new TelaJogo(frame));
                frame.revalidate();
                frame.repaint();
            });

            this.add(btnJogar);

            ImageIcon comoJogarNormal = new ImageIcon(getClass().getResource("/res/btn_como_jogar_normal.png"));
            ImageIcon comoJogarHover = new ImageIcon(getClass().getResource("/res/btn_como_jogar_hover.png"));

            btnComoJogar = new JButton(comoJogarNormal);
            btnComoJogar.setBounds(500, 490, 270, 130);

            btnComoJogar.setBorderPainted(false);
            btnComoJogar.setContentAreaFilled(false);
            btnComoJogar.setFocusable(false);
            btnComoJogar.setOpaque(false);

            btnComoJogar.setRolloverIcon(comoJogarHover);

            btnComoJogar.addActionListener(e -> {
                GerenciadorAudio.tocarSom("/res/som_click.wav");
                frame.getContentPane().removeAll();
                frame.add(new TelaInstrucoes(frame));
                frame.revalidate();
                frame.repaint();
            });

            this.add(btnComoJogar);

        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(imgMenu, 0, 0, getWidth(), getHeight(), null);
        }
    }

