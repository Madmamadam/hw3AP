package model;

import control.MainMenu_controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class SwitchButton extends javax.swing.JFrame {
    Configs configs = Configs.getInstance();
    String targetValue;
    private JPanel panel;
    private JButton leftButton ;
    private JLabel  valueLabel;
    private JButton rightButton ;
    private ArrayList<String> options;
    private int optionIndex;
    public SwitchButton(ArrayList<String> optionarr ,String targetValue) {
        this.targetValue = targetValue;
        optionIndex = Configs.getIndex(this.targetValue);
//        config.get
        this.options=optionarr;
        panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftButton = new JButton("<");
        valueLabel = new JLabel(options.get(optionIndex));
        rightButton = new JButton(">");
        panel.add(leftButton);
        panel.add(valueLabel);
        panel.add(rightButton);
        buttonListener(this);
    }

    public JPanel getPanel() {
        return panel;
    }

    private void buttonListener(SwitchButton switchButton) {
        leftButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainMenu_controller.switchButtonClicked(switchButton,false);
            }
        });
        rightButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainMenu_controller.switchButtonClicked(switchButton,true);
            }
        });

    }

    public int getOptionIndex() {
        return optionIndex;
    }
    private void setOptionIndex(int optionIndex) {
        this.optionIndex = optionIndex;
        this.valueLabel.setText(options.get(optionIndex));

    }
    public void safeSetOptionIndex(int optionIndex) {
        if(optionIndex>=options.size()){
            optionIndex=options.size()-1;
        }
        if(optionIndex<0){
            optionIndex=0;
        }
        setOptionIndex(optionIndex);
    }

    public String getTargetValue() {
        return targetValue;
    }
}
