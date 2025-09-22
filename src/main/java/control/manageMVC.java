package control;

import model.Configs;
import model.MessyTetris_model;
import view.GlobalKeyboardActivator;
import view.MessyTetris_casualView;

import static control.Game_main.tetris_connectedToKeyboard;

public class manageMVC {
    public static void loadGameMVC(){
        MessyTetris_model messyTetrisModel = new MessyTetris_model();
        MessyTetris_casualView messyTetris_casualView = new MessyTetris_casualView(messyTetrisModel);
        messyTetrisModel.observerrs.add(messyTetris_casualView);
        GlobalKeyboardActivator.activate();
        tetris_connectedToKeyboard= messyTetrisModel;


    }
}
