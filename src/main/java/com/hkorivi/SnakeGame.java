package com.hkorivi;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class SnakeGame extends JFrame{
    public SnakeGame() {
        initUI();
    }
    private void initUI() {
        setLayout(new BorderLayout());
        add(new GamePanel(), BorderLayout.CENTER);
        setTitle("Snake Game");
        setSize(410,410);
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        // C:\EXTRA\SnakeLadderGame\src\Resource\snake.png
        ImageIcon imageIcon = new ImageIcon(getClass().getResource("jetbrains://idea//navigate//reference?project=SnakeGame&path=snake.png"), "snake.png");
         if (imageIcon != null) setIconImage(imageIcon.getImage());
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        // Add a window listener to handle the close operation
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent we) {
                // Show the confirmation dialog
                int result = JOptionPane.showConfirmDialog(
                        SnakeGame.this,
                        "Are you sure you want to exit?",
                        "Exit Confirmation",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                // Handle user's response
                if (result == JOptionPane.YES_OPTION) {
                    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                } else {
                    setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
                }
            }
        });
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            JFrame ex = new SnakeGame();
            ex.setVisible(true);
        });
    }
}
