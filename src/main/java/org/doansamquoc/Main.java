package org.doansamquoc;

import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import org.doansamquoc.configs.Config;
import org.doansamquoc.controllers.DashboardController;
import org.doansamquoc.models.TicTacToe;
import org.doansamquoc.views.Dashboard;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatMacDarkLaf());
        } catch (UnsupportedLookAndFeelException exception) {
            System.err.println("Init FlatLaf failed: " + exception.getMessage());
        }

        int SIZE = Config.getInt("game.mode");
        startGame(SIZE);
    }

    public static void startGame(int size) {
        TicTacToe model = new TicTacToe(size, 4);
        Dashboard view = new Dashboard(size);
        new DashboardController(view, model).display();
    }
}
