package org.doansamquoc.controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.ButtonModel;
import javax.swing.JButton;
import javax.swing.JOptionPane;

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
            btn.setEnabled(true);
        }
        ticTacToe.reset();
        xTurn = true;
    }

    class ToogleButtonListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            JButton btn = (JButton) e.getSource();
            int index = (int) btn.getClientProperty("index");

            boolean valid = ticTacToe.makeMove(index, xTurn);
            if (valid) {
                btn.setText(xTurn ? "X" : "O");
                btn.setEnabled(false);
                int result = ticTacToe.checkWinner();
                System.out.println("Index: " + index + " Result: " + result);

                switch (result) {
                    case 1:
                        JOptionPane.showMessageDialog(dashboard, "X Win!");
                        resetBoard();
                        break;
                    case 2:
                        JOptionPane.showMessageDialog(dashboard, "O Win!");
                        resetBoard();
                        break;
                    case -1:
                        JOptionPane.showMessageDialog(dashboard, "DRAW!");
                        resetBoard();
                        break;
                    default:
                        xTurn = !xTurn;
                        break;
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

}
