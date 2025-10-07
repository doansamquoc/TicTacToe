package org.doansamquoc.controllers;

import org.doansamquoc.models.TicTacToe;
import org.doansamquoc.views.Dashboard;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashboardController {
    private final Dashboard dashboard;
    private final TicTacToe ticTacToe;
    private boolean xTurn = true;

    public DashboardController(Dashboard dashboard, TicTacToe ticTacToe) {
        this.dashboard = dashboard;
        this.ticTacToe = ticTacToe;
        dashboard.addToggleButtonActionListener(new ToogleButtonListener());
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

    class ToogleButtonListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            JButton btn = (JButton) e.getSource();
            int index = (int) btn.getClientProperty("index");

            if (btn.getText().isEmpty()) {
                boolean valid = ticTacToe.makeMove(index, xTurn);
                if (valid) {
                    btn.setText(xTurn ? "X" : "O");
                    int result = ticTacToe.checkWinner();
                    System.out.println("Index: " + index + " Result: " + result);

                    if (result == 1) {
                        JOptionPane.showMessageDialog(dashboard, "X thắng!");
                        resetBoard();
                    } else if (result == 2) {
                        JOptionPane.showMessageDialog(dashboard, "O thắng!");
                        resetBoard();
                    } else if (result == -1) {
                        JOptionPane.showMessageDialog(dashboard, "Hòa!");
                        resetBoard();
                    } else {
                        xTurn = !xTurn;
                    }
                }
            }
        }

        private void resetBoard() {
            for (JButton btn : dashboard.getButtons()) {
                btn.setText("");
            }
            ticTacToe.reset(); // reset lại model
            xTurn = true;
        }

    }
}
