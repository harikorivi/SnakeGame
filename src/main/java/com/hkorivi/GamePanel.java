package com.hkorivi;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GamePanel extends JPanel implements ActionListener {
    private final int B_WIDTH = 400;
    private final int B_HEIGHT = 400;
    private final int DOT_SIZE = 10;
    private final int ALL_DOTS = 1600;
    private final int RAND_POS = 29;
    private final int DELAY = 140;

    private final int[] x = new int[ALL_DOTS];
    private final  int[] y = new int[ALL_DOTS];

    private int dots;
    private int food_x;
    private int food_y;

    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private boolean inGame = true;

    private JButton restartButton;
    private Timer timer;
    private JPanel gameArea;

    public  GamePanel() {
        initBoard();
    }
    private  void restartGame() {
        inGame = true;
        restartButton.setVisible(false);
        loadGame();
        repaint();
    }
    private void initBoard() {
        //setLayout(new BorderLayout());
        setLayout(new BorderLayout());
        /*GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        //gbc.anchor = GridBagConstraints.CENTER;
        gbc.anchor = GridBagConstraints.LINE_START;*/

        // Create game area panel
        gameArea = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                doDrawing(g);
            }
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(B_WIDTH,B_HEIGHT);
            }
        };
        //gameArea.setPreferredSize(new Dimension(B_WIDTH,B_HEIGHT));
        gameArea.setBackground(Color.black);
        Border border = BorderFactory.createLineBorder(Color.RED, 10); // Create a border with line format
        gameArea.setBorder(border); // Set the border to the game area panel
        add(gameArea);

        // Set up key listener and focus
        addKeyListener(new TAdapter());
        setFocusable(true);
        setBackground(Color.black);

//        setPreferredSize(new Dimension(B_WIDTH,B_HEIGHT));
//        setBorder(BorderFactory.createLineBorder (Color.RED,5));
        //setBorder(new EmptyBorder(10, 10, 10, 10));
        //setBorder(new BasicBorders.MarginBorder());
        restartButton = new JButton("Restart");
        restartButton.setBounds(B_WIDTH/2 - 40,B_HEIGHT/2 -40,100, 60); //Position to the button
        restartButton.setVisible(false);
        restartButton.addActionListener(e -> restartGame());
        gameArea.setLayout(null); // Use absolute positioning within game area
        gameArea.add(restartButton);

        loadGame();
    }
    private void loadGame() {
        dots = 3;
        for(int z=0; z< dots; z++) {
            x[z] = 50 - z* 10;
            y[z] = 50;
        }
        locateFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }
    private void doDrawing(Graphics g) {
        if(inGame) {
            g.setColor(Color.MAGENTA);
            g.fillRect(food_x,food_y,DOT_SIZE,DOT_SIZE);
            for (int z = 0; z< dots; z++) {
                if (z == 0) {
                    g.setColor(Color.green);
                    g.fillRect(x[z], y[z], DOT_SIZE, DOT_SIZE);
                } else {
                    g.setColor(Color.CYAN);
                    g.fillRect(x[z],y[z],DOT_SIZE,DOT_SIZE);
                }
            }
            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);

        }
    }
    private void gameOver(Graphics g) {
        String msg= "Game Over, Score is: " + dots ;
        g.setColor(Color.RED);
        g.drawString(msg, B_WIDTH/4, B_HEIGHT/4);
        restartButton.setVisible(true);
    }
    private void checkFood() {
        if ((x[0]== food_x) && (y[0]==food_y)) {
            dots++;
            locateFood();
        }
    }
    private void move() {
        for(int z=dots; z>0; z--){
            x[z]= x[(z-1)];
            y[z]= y[(z-1)];

        }
        if (leftDirection) {
            x[0] -= DOT_SIZE;
        }
        if(rightDirection) {
            x[0] += DOT_SIZE;
        }
        if(upDirection) {
            y[0] -= DOT_SIZE;
        }
        if (downDirection) {
            y[0] += DOT_SIZE;
        }
    }
    private  void checkCollision() {
        for (int z= dots; z> 0; z--) {
            if ((z>3) && (x[0]==x[z]) && (y[0] == y[z])) {
                inGame = false;
                break;
            }
        }
        if(y[0]>= B_HEIGHT) {
            inGame = false;
        }
        if (y[0] < 0) {
            inGame = false;
        }
        if (x[0] >= B_WIDTH) {
            inGame= false;
        }
        if (x[0] < 0) {
            inGame = false;
        }
        if (!inGame) {
            timer.stop();
        }
    }
    private void locateFood() {
        int r= (int) (Math.random() * RAND_POS);
        food_x = ((r * DOT_SIZE));
        r = (int) (Math.random() * RAND_POS);
        food_y = ((r * DOT_SIZE));
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(inGame) {
            checkFood();
            checkCollision();
            move();
        }
        repaint();
    }

    private  class  TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();
            //System.out.println(key+"Key value entered now");
            if((key == KeyEvent.VK_LEFT) && (!rightDirection)) {
                leftDirection = true;
                upDirection = false;
                downDirection= false;
            }

            if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
            }
            if ((key == KeyEvent.VK_UP) && (!downDirection)) {
                upDirection = true;
                rightDirection = false;
                leftDirection = false;
            }
            if ( (key == KeyEvent.VK_DOWN) && (!upDirection)) {
                downDirection = true;
                rightDirection = false;
                leftDirection = false;
            }
        }
    }
}
