package control;

import model.MessyTetris_model;
import view.MessyTetris_casualView;

public class MessyTetrisMenu_controller {
    MessyTetris_model model;
    MessyTetris_casualView view;

    public MessyTetrisMenu_controller(MessyTetris_model model , MessyTetris_casualView view) {
        this.model=model;
        this.view=view;
    }

    public void pauseMenu_clicked(){
        if (model.started && !model.isGameOver()) {
            if (!model.paused) {
                model.goToPause();
                view.pauseButton.setText("Resume");
            } else {
                model.goToContinue();
                view.pauseButton.setText("Pause");
            }
        }
    }

    public void startButtonClicked() {
        if (!model.started) {
            model.startGame();
            view.startButton.setText("Reset");
        } else {
            model.resetGame();
            view.startButton.setText("Start");
        }
    }
}
