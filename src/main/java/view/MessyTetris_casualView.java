package view;

import model.MessyTetris_model;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

import static model.MessyTetris_model.logger;

public class MessyTetris_casualView extends JFrame implements Observerr {
    MessyTetris_model messyTetris_model;

    JLabel labelScore;
    JButton startButton;
    JButton pauseButton;
    GamePanel gamePanel;
    JPanel sidePanel;

    public MessyTetris_casualView() {
        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            logger.error("error: ", throwable);
            logger.error("coordinate Checking");
            int[] xs = getXCoordinates();
            int[] ys = getYCoordinates();
            for (int i = 0; i < 4; i++) {
                int x = shapePosition[0] + xs[i];
                int y = shapePosition[1] + ys[i];
                logger.error("x:" + x +" y:"+ y);
            }
        });
        setSize(430, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        gamePanel = new GamePanel();
        gamePanel.setBounds(10, 10, 210, 400);
        gamePanel.setVisible(true);
        add(gamePanel);

        sidePanel = new JPanel();
        sidePanel.setVisible(true);
        sidePanel.setLayout(null);
        sidePanel.setBackground(new Color(0, 0, 50));
        sidePanel.setBounds(230, 10, 180, 400);
        sidePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.WHITE),
                "", TitledBorder.CENTER, TitledBorder.TOP,
                new Font("Arial", Font.PLAIN, 12),
                Color.WHITE));
        add(sidePanel);

        labelScore = new JLabel("Score", SwingConstants.CENTER);
        labelScore.setForeground(Color.WHITE);
        labelScore.setFont(new Font("Arial", Font.BOLD, 15));
        labelScore.setBounds(40, 30, 100, 24);
        sidePanel.add(labelScore);

        JLabel labelScoreUpdateLocal = new JLabel("0", SwingConstants.CENTER);
        labelScoreUpdateLocal.setOpaque(true);
        labelScoreUpdateLocal.setBackground(new Color(150, 150, 255));
        labelScoreUpdateLocal.setFont(new Font("Arial", Font.BOLD, 10));
        labelScoreUpdateLocal.setBounds(40, 60, 100, 38);
        sidePanel.add(labelScoreUpdateLocal);

        startButton = new JButton("Start");
        startButton.setBounds(20, 120, 70, 30);
        sidePanel.add(startButton);
        pauseButton = new JButton("Pause");
        pauseButton.setBounds(100, 120, 70, 30);
        sidePanel.add(pauseButton);

        startButton.addActionListener(e -> {
            if (!started) {
                startGame();
                startButton.setText("Reset");
                started = true;
            } else {
                resetGame();
                startButton.setText("Start");
                started = false;
            }
        });
        pauseButton.addActionListener(e -> {

            if (started && !gameOver()) {
                if (!paused) {
                    timer.stop();
                    pauseButton.setText("Resume");
                    paused = true;
                } else {
                    timer.start();
                    pauseButton.setText("Pause");
                    paused = false;
                }
            }
        });

        timer = new Timer(500, e -> {
            mainObject_Controller.dropShape();
            labelScoreUpdateLocal.setText(String.valueOf(panelScore));
        });
        gamePanel.setFocusable(true);
        setVisible(true);
    }

}
    @Override
    public void model_edited_notification() {

    }
}
