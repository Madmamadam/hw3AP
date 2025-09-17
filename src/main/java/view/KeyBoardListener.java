package view;

import control.Keyboard_controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

class KeyBoardListener implements KeyListener {
    @Override
    public void keyTyped(KeyEvent e) {
    }
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            Keyboard_controller.Vk_UPClicked();

        } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            mainObject_Controller.dropShape();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            mainObject_Controller.moveRight();
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            mainObject_Controller.moveLeft();
        }
        repaint();
    }
    @Override
    public void keyReleased(KeyEvent e) { }
}


