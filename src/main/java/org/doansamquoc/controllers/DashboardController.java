package org.doansamquoc.controllers;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.ButtonModel;
import javax.swing.JButton;

import org.doansamquoc.Main;
import org.doansamquoc.configs.Config;
import org.doansamquoc.helpers.DialogHelper;
import org.doansamquoc.models.TicTacToe;
import org.doansamquoc.views.Dashboard;

public class DashboardController {
    private final Dashboard dashboard;
    private final TicTacToe ticTacToe;
    private boolean xTurn = true;

    public DashboardController(Dashboard dashboard, TicTacToe ticTacToe) {
        this.dashboard = dashboard;
        this.ticTacToe = ticTacToe;
        dashboard.addToggleButtonActionListener(new ToogleButtonListener());
        dashboard.addGameModeActionListener(new GameModeActionListener());
        dashboard.addNewGameActionListener(new NewGameActionListener());
        dashboard.addExitGameActionListener(new ExitGameActionListener());
        dashboard.AddAboutActionListener(new AboutActionListener());
    }

    public void display() {
        dashboard.setVisible(true);
    }

    public void hide() {
        dashboard.setVisible(false);
    }

    public void dispose() {
        dashboard.dispose();
    }

    private void resetBoard() {
        for (JButton btn : dashboard.getButtons()) {
            btn.setText("");
            btn.setBackground(Color.DARK_GRAY);
        }
        ticTacToe.reset();
        xTurn = true;
    }

    class ToogleButtonListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            JButton btn = (JButton) e.getSource();
            int index = (int) btn.getClientProperty("index");

            if ("".equals(btn.getText())) {
                boolean valid = ticTacToe.makeMove(index, xTurn);
                if (valid) {
                    btn.setText(xTurn ? "X" : "O");
                    btn.setForeground(xTurn ? Color.RED : Color.GREEN);
                    btn.setBackground(xTurn ? new Color(125, 80, 93) : new Color(56, 97, 53));
                    int result = ticTacToe.checkWinner();
                    System.out.println("Index: " + index + " Result: " + result);

                    switch (result) {
                        case 1:
                            DialogHelper.info(dashboard, "X Win!");
                            resetBoard();
                            break;
                        case 2:
                            DialogHelper.info(dashboard, "O Win!");
                            resetBoard();
                            break;
                        case -1:
                            DialogHelper.info(dashboard, "DRAW!");
                            resetBoard();
                            break;
                        default:
                            xTurn = !xTurn;
                            break;
                    }
                }
            }
        }
    }

    class GameModeActionListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            ButtonGroup buttonGroup = dashboard.getModeGroup();
            ButtonModel selectdModel = buttonGroup.getSelection();

            if (selectdModel != null) {
                String gameModeValue = selectdModel.getActionCommand();
                int newSize = Integer.parseInt(gameModeValue);
                Config.set("game.mode", gameModeValue);
                Config.save();

                newGame(newSize);
            } else {
                DialogHelper.error(dashboard, "Cannot load game mode. Try again.");
            }
        }
    }

    public void newGame(int size) {
        dispose();
        Main.startGame(size);
    }

    class NewGameActionListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            resetBoard();
        }
    }

    class ExitGameActionListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            dispose();
        }

    }

    class AboutActionListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            DialogHelper.info(dashboard,
                    "Built by Sam.\nSource code: https://github.com/doansamquoc/TicTacToe.\nThanks.");
        }

    }
}
