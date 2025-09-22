package view;

import control.MessyTetrisMenu_controller;
import model.Configs;
import model.MessyTetris_model;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

import static helpermethods.ArrayMethods.getMin;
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
    int horizontalCells;
    int verticalCells;
    int windowWidth;
    int windowHeight;
    int sideWidth=210;
    int gamePanelWidth;



    public MessyTetris_casualView(MessyTetris_model model) {
        Configs configs = Configs.getInstance();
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


        horizontalCells=model.boardCells.length;
        verticalCells=model.boardCells[0].length;

        //for abbreviation
        windowWidth=configs.getResolutionPairs().get(configs.getResolutionIndex()).first;
        windowHeight=configs.getResolutionPairs().get(configs.getResolutionIndex()).second;


        setSize(windowWidth, windowHeight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);


        gamePanel = new GamePanel();
        gamePanelWidth=windowWidth-sideWidth;
        gamePanel.setBounds(10, 10, gamePanelWidth, windowHeight);
        gamePanel.setVisible(true);
        add(gamePanel);

        sidePanel = new JPanel();
        sidePanel.setVisible(true);
        sidePanel.setLayout(null);
        sidePanel.setBackground(new Color(0, 0, 50));
        sidePanel.setBounds(gamePanel.getX()+gamePanel.getWidth(), 10, sideWidth, windowHeight);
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
            //for abbreviation
            int[] lenths ={windowHeight/horizontalCells+1,gamePanelWidth/verticalCells+1};
            int eachCellLength = getMin(lenths);
            logger.info("paintComponentCatch");
            gamePanel.setFocusable(true);
            gamePanel.requestFocusInWindow();
            super.paintComponent(g);
            g.setColor(Color.BLUE);
            for (int i = 0; i <= verticalCells; i++) {
                g.drawLine(i * eachCellLength, 0, i * eachCellLength, horizontalCells*eachCellLength);
            }
            for (int i = 0; i <=  horizontalCells; i++) {
                g.drawLine(0, i * eachCellLength, verticalCells*eachCellLength, i * eachCellLength);
            }
            if (model.newShapeGenerated) {
                int[] xs = model.getXCoordinates();
                int[] ys = model.getYCoordinates();
                g.setColor(Color.MAGENTA);
                for (int i = 0; i < 4; i++) {
                    int x = (model.shapePosition[0] + xs[i]) * eachCellLength;
                    int y = (model.shapePosition[1] + ys[i]) * eachCellLength;
                    g.fill3DRect(x, y, eachCellLength-1, eachCellLength-1, true);
                }
            }
            g.setColor(Color.GREEN);
            for (int i = 0; i <  horizontalCells; i++) {
                for (int j = 0; j < verticalCells; j++) {
                    if (model.boardCells[i][j]) {
                        g.fill3DRect(j * eachCellLength, i * eachCellLength, eachCellLength-1, eachCellLength-1, true);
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

