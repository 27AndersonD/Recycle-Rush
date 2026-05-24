import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.sound.sampled.Clip;


public class TelaJogo extends JPanel implements ActionListener, KeyListener {
    private Timer timer;
    private Lixeira jogador;
    private ArrayList<Lixo> listaLixos;
    private int pontos = 0;
    private Image imagemFundo;
    private int tempoRestante = 30; // Tempo em segundos
    private Timer timerCronometro;
    private boolean jogoAtivo = true; // Para saber quando parar tudo
    private JButton btnReiniciar;
    private JButton btnHome;
    private Image imgGameOver;
    private JFrame framePrincipal;
    private Clip musicaBackground;


    public TelaJogo(JFrame frame) {
        this.framePrincipal = frame;
        setFocusable(true);
        addKeyListener(this);
        imagemFundo = new ImageIcon(getClass().getResource("res/Plano_fundo.png")).getImage();
        jogador = new Lixeira(350, 500); //posição inicial da lixeira
        listaLixos = new ArrayList<>();


        this.setLayout(null);
        //imagem Game Over
        imgGameOver = new ImageIcon(getClass().getResource("res/tela_gameover.png")).getImage();

        //iniciar musica
        this.musicaBackground = GerenciadorAudio.tocarMusica("/res/musica_fundo.wav");

        //botão reiniciar
        ImageIcon imgNormal = new ImageIcon(getClass().getResource("/res/btn_reiniciar_normal.png"));
        ImageIcon imgHover = new ImageIcon(getClass().getResource("/res/btn_reiniciar_hover.png"));

        btnReiniciar = new JButton(imgNormal);
        btnReiniciar.setBounds(500, 360, 270, 130);
        btnReiniciar.setFocusable(false); //para o teclado continuar funcionando
        btnReiniciar.setVisible(false);

        btnReiniciar.setOpaque(false);
        btnReiniciar.setContentAreaFilled(false);
        btnReiniciar.setBorderPainted(false);
        btnReiniciar.setFocusable(false);

        btnReiniciar.setRolloverIcon(imgHover);

        add(btnReiniciar);

        btnReiniciar.addActionListener(e -> {
            GerenciadorAudio.tocarSom("/res/som_click.wav");
            reiniciarJogo();
        });

        // botão home
        ImageIcon menuNormal = new ImageIcon(getClass().getResource("/res/btn_menu_normal.png"));
        ImageIcon menuHover = new ImageIcon(getClass().getResource("/res/btn_menu_hover.png"));

        btnHome = new JButton(menuNormal);
        btnHome.setBounds(500, 500, 270, 130);
        btnHome.setFocusable(false);
        btnHome.setVisible(false);

        btnHome.setOpaque(false);
        btnHome.setContentAreaFilled(false);
        btnHome.setBorderPainted(false);
        btnHome.setFocusable(false);

        btnHome.setRolloverIcon(menuHover);

        add(btnHome);

        btnHome.addActionListener(e -> {
            GerenciadorAudio.tocarSom("/res/som_click.wav");
            timer.stop();
            timerCronometro.stop();

            //para a musica quando clicar em menu
            if (musicaBackground != null && musicaBackground.isRunning()) {
                musicaBackground.stop();
            }

            framePrincipal.getContentPane().removeAll();
            framePrincipal.add(new MenuInicial(framePrincipal));
            framePrincipal.revalidate();
            framePrincipal.repaint();
        });

        // adiciona os botões ao painel
        this.add(btnReiniciar);
        this.add(btnHome);

        //loop do jogo
        timer = new Timer(16, this);
        timer.start();

        //timer do jogo
        timerCronometro = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (tempoRestante > 0 && jogoAtivo) {
                    tempoRestante--;
                } else {
                    jogoAtivo = false;
                    btnReiniciar.setVisible(true);
                    btnHome.setVisible(true);
                    if (musicaBackground != null && musicaBackground.isRunning()) {
                        try {
                            musicaBackground.stop();
                            musicaBackground.close();
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                    GerenciadorAudio.tocarSom("/res/som_gameover.wav");
                    revalidate();
                    repaint();
                    ((Timer)e.getSource()).stop();
                }
            }
        });
        timerCronometro.start();
        SwingUtilities.invokeLater(() -> {
            this.requestFocusInWindow();
        });

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (imagemFundo != null) {
            g.drawImage(imagemFundo, 0, 0, getWidth(), getHeight(), null);
        }

        //APARENCIA DO TIMER
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Tempo: " + tempoRestante, 1120, 40); //posição a direita em cima

        //desenha os elementos do jogo
        g.setColor(Color.WHITE);
        g.drawString("Pontos: " + pontos, 20, 40);
        jogador.desenhar(g);
        for (Lixo l : listaLixos) {
            l.desenhar(g);
        }

        if (!jogoAtivo) {

            g.drawImage(this.imgGameOver, 0, 0, getWidth(), getHeight(), this);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Pontos:" + pontos, 500, 300);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (jogoAtivo) {
            jogador.atualizar();

            if (listaLixos.size() < 8 && Math.random() < 0.020) {
                double chance = Math.random();
                if (chance < 0.20) {
                    listaLixos.add(new Lixo(getWidth(), "res/garrafa.png", "Plastico"));
                } else if (chance < 0.40) {
                    listaLixos.add(new Lixo(getWidth(), "res/lata.png", "Metal"));
                } else if (chance < 0.60) {
                    listaLixos.add(new Lixo(getWidth(), "res/papel.png", "Papel"));
                } else if (chance < 0.80) {
                    listaLixos.add(new Lixo(getWidth(), "res/vidro.png", "Vidro"));
                } else {
                    listaLixos.add(new Lixo(getWidth(), "res/organico.png", "Organico"));
                }
            }

            // mover lixos e checar colisão
            for (int i = 0; i < listaLixos.size(); i++) {
                Lixo l = listaLixos.get(i);
                l.cair();

                if (l.colideCom(jogador)) {
                    if (l.getTipo().equals("Organico")) {
                        pontos -= 20;//penalidade maior por "sujar" a lixeira
                        tempoRestante -= 10; //PENALIDADE: Perde 10 segundos

                        //garante que o tempo não fique negativo
                        if (tempoRestante < 0) tempoRestante = 0;
                        if (pontos < 0) pontos = 0;
                        // tocar um som de erro
                        GerenciadorAudio.tocarSom("/res/som_erro.wav");

                    } else if (l.getTipo().equals(jogador.getTipoAtual())) {
                        pontos += 10;
                        tempoRestante += 2;  //ganha 2 segundos por acerto
                        // tocar um som de ponto+
                        GerenciadorAudio.tocarSom("/res/som_ponto.wav");

                    } else {
                        pontos -= 5;
                        if (pontos < 0) pontos = 0;//garante que os pontos nao fiquem negativos
                        // tocar um som de erro
                        GerenciadorAudio.tocarSom("/res/som_erro.wav");
                    }
                    listaLixos.remove(i);
                    i--;
                } else if (l.saiuDaTela(720)){
                    listaLixos.remove(i);
                    i--;
                }
            }
            repaint();
        }
    }
    //controles do teclado
    @Override
    public void keyPressed(KeyEvent e) {
        //movimentação
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_LEFT) jogador.setVelX(-8);
        if (tecla == KeyEvent.VK_RIGHT) jogador.setVelX(8);

        // TROCA O TIPO DE LIXEIRA
        if (tecla == KeyEvent.VK_1) jogador.setTipo("Plastico");
        if (tecla == KeyEvent.VK_2) jogador.setTipo("Metal");
        if (tecla == KeyEvent.VK_3) jogador.setTipo("Papel");
        if (tecla == KeyEvent.VK_4) jogador.setTipo("Vidro");
        }

    @Override
    public void keyReleased(KeyEvent e) {
        int tecla = e.getKeyCode();
        //quando soltar a tecla, a lixeira para
        if (tecla == KeyEvent.VK_LEFT || tecla == KeyEvent.VK_RIGHT) {
            jogador.setVelX(0);
        }
    }

    public void keyTyped(KeyEvent e) {}

    public void reiniciarJogo() {
        //reset da musica
        if (this.musicaBackground != null) {
            try {
                this.musicaBackground.stop();
                this.musicaBackground.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        this.musicaBackground = GerenciadorAudio.tocarMusica("/res/musica_fundo.wav");

        //reseta as variáveis de estado
        pontos = 0;
        tempoRestante = 30;
        listaLixos.clear();
        jogoAtivo = true;

        //esconde os botões novamente
        btnReiniciar.setVisible(false);
        btnHome.setVisible(false);

        //reinicia os timers
        timer.start();
        timerCronometro.start();

        //teclado volta a funcionar
        this.requestFocusInWindow();

        repaint();
    }
}


