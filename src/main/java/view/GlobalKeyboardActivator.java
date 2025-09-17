package view;

import control.Keyboard_controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import java.awt.KeyEventDispatcher;
import java.awt.KeyboardFocusManager;
import java.awt.event.KeyEvent;

public class GlobalKeyboardActivator {

    private static boolean isActivated = false;

    /**
     * This method registers a global KeyEventDispatcher to listen for key presses
     * throughout the entire application, regardless of which component has focus.
     * It should be called only once at the start of the application.
     */
    public static void activate() {
        // To prevent registering the listener multiple times
        if (isActivated) {
            return;
        }

        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(new KeyEventDispatcher() {
            @Override
            public boolean dispatchKeyEvent(KeyEvent e) {
                // We are only interested in the KEY_PRESSED event
                if (e.getID() == KeyEvent.KEY_PRESSED) {

                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_UP:
                            Keyboard_controller.Vk_UPClicked();
                            break;
                        case KeyEvent.VK_DOWN:
                            Keyboard_controller.VK_DOWNClicked();
                            break;
                        case KeyEvent.VK_RIGHT:
                            Keyboard_controller.VK_RIGHTClicked();
                            break;
                        case KeyEvent.VK_LEFT:
                            Keyboard_controller.VK_LEFTClicked();
                            break;
                    }
                }

                // Return false to allow the event to be passed on to the focused component
                return false;
            }
        });

        isActivated = true;
    }
}


