package org.doansamquoc;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import org.doansamquoc.controllers.DashboardController;
import org.doansamquoc.models.TicTacToe;
import org.doansamquoc.views.Dashboard;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatMacDarkLaf());
        } catch (UnsupportedLookAndFeelException exception) {
            exception.printStackTrace();
        }

        int size = 15;
        Dashboard dashboard = new Dashboard(size);
        TicTacToe ticTacToe = new TicTacToe(size, 3);
        DashboardController dashboardController = new DashboardController(dashboard, ticTacToe);
        dashboardController.display();
    }
}
