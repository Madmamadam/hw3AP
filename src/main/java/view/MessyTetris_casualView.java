package view;

import control.MessyTetrisMenu_controller;
import model.MessyTetris_model;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

import static model.MessyTetris_model.logger;

public class MessyTetris_casualView extends JFrame implements Observerr {
    MessyTetris_model model;
    MessyTetrisMenu_controller menuController;

    JLabel labelScore;
    public JButton startButton;
    public JButton pauseButton;
    GamePanel gamePanel;
    JPanel sidePanel;
    JLabel labelScoreUpdateLocal;



    public MessyTetris_casualView(MessyTetris_model model) {
        this.model = model;
        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            logger.error("error: ", throwable);
            logger.error("coordinate Checking");
            int[] xs = model.getXCoordinates();
            int[] ys = model.getYCoordinates();
            for (int i = 0; i < 4; i++) {
                int x = model.shapePosition[0] + xs[i];
                int y = model.shapePosition[1] + ys[i];
                logger.error("x:" + x +" y:"+ y);
            }
        });

        //connect to controller and set model for controller
        MessyTetrisMenu_controller menuController = new MessyTetrisMenu_controller(model , this);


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

        labelScoreUpdateLocal = new JLabel("0", SwingConstants.CENTER);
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
            menuController.startButtonClicked();
        });
        pauseButton.addActionListener(e -> {
            menuController.pauseMenu_clicked();
        });


        gamePanel.setFocusable(true);
        setVisible(true);

    }


    @Override
    public void model_edited_notification_received() {
        labelScoreUpdateLocal.setText(String.valueOf(model.panelScore));
        repaint();
    }


    class GamePanel extends JPanel {
        public void paintComponent(Graphics g) {
            logger.info("paintComponent");
            gamePanel.setFocusable(true);
            gamePanel.requestFocusInWindow();
            super.paintComponent(g);
            g.setColor(Color.BLUE);
            for (int i = 0; i <= 10; i++) {
                g.drawLine(i * 20, 0, i * 20, 400);
            }
            for (int i = 0; i <=  20; i++) {
                g.drawLine(0, i * 20, 200, i * 20);
            }
            if (model.newShapeGenerated) {
                int[] xs = model.getXCoordinates();
                int[] ys = model.getYCoordinates();
                g.setColor(Color.MAGENTA);
                for (int i = 0; i < 4; i++) {
                    int x = (model.shapePosition[0] + xs[i]) * 20;
                    int y = (model.shapePosition[1] + ys[i]) * 20;
                    g.fill3DRect(x, y, 19, 19, true);
                }
            }
            g.setColor(Color.GREEN);
            for (int i = 0; i <  20; i++) {
                for (int j = 0; j < 10; j++) {
                    if (model.boardCells[i][j]) {
                        g.fill3DRect(j * 20, i * 20, 19, 19, true);
                    }
                }
            }
            if (model.isGameOver()) {
                g.setColor(Color.MAGENTA);
                g.setFont(new Font("Arial", Font.BOLD, 20));
                g.drawString("GAME OVER", 30, 200);
            }
        }
    }
}

