package org.doansamquoc.views;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;

import org.doansamquoc.configs.Config;

public class Dashboard extends JFrame {
    private JPanel boardPanel;
    private JMenuBar menuBar;
    private JMenu gameMenu;

    private JMenu modeMenu;
    private ButtonGroup modeGroup;
    private JRadioButtonMenuItem[] radioButtonMenuItems;

    private JMenuItem newGameItem;
    private JMenuItem exitItem;

    private JMenu helpMenu;
    private JMenuItem aboutItem;

    private JButton[] buttons;
    private final int SIZE;

    private static final int MODE_SIZE = Config.getInt("game.mode.size");
    private static final int GAME_MODE = Config.getInt("game.mode");

    public Dashboard(int size) {
        SIZE = size;
        initComponent();
        renderBoard();
    }

    private void initComponent() {
        this.setTitle("Tic Tac Toe");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(new Dimension(500, 500));
        this.setLayout(new BorderLayout());

        boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(SIZE, SIZE, 5, 5));
        this.add(boardPanel, BorderLayout.CENTER);

        menuBar = getMyMenuBar();
        this.setJMenuBar(menuBar);
    }

    private JMenuBar getMyMenuBar() {
        JMenuBar jMenuBar = new JMenuBar();

        JMenu jGameMenu = getGameMenu();
        JMenu jHelpMenu = getHelpMenu();
        jMenuBar.add(jGameMenu);
        jMenuBar.add(jHelpMenu);
        return jMenuBar;
    }

    private JMenu getHelpMenu() {
        helpMenu = new JMenu("Help");
        aboutItem = new JMenuItem("About");
        helpMenu.add(aboutItem);
        return helpMenu;
    }

    private JMenu getGameMenu() {
        gameMenu = new JMenu("Game");
        modeMenu = new JMenu("Mode");
        newGameItem = new JMenuItem("New Game");
        exitItem = new JMenuItem("Exit");

        modeGroup = new ButtonGroup();
        radioButtonMenuItems = new JRadioButtonMenuItem[MODE_SIZE];

        for (int i = 0; i < MODE_SIZE; i++) {
            int modeValue = i + 3;
            String label = String.format("%d x %d", modeValue, modeValue);
            boolean isSelected = (GAME_MODE == modeValue);

            JRadioButtonMenuItem item = new JRadioButtonMenuItem(label, isSelected);
            item.setActionCommand(String.format("%d", modeValue));

            radioButtonMenuItems[i] = item;

            modeGroup.add(item);
            modeMenu.add(item);
        }

        gameMenu.add(modeMenu);
        gameMenu.add(newGameItem);
        gameMenu.add(exitItem);
        return gameMenu;
    }

    private void renderBoard() {
        int buttonQualities = SIZE * SIZE;
        buttons = new JButton[buttonQualities];
        for (int i = 0; i < buttonQualities; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 32));
            buttons[i].putClientProperty("index", i);
            boardPanel.add(buttons[i]);
        }
    }

    public JButton[] getButtons() {
        return buttons;
    }

    public void addToggleButtonActionListener(ActionListener actionListener) {
        for (JButton btn : buttons) {
            btn.addActionListener(actionListener);
        }
    }

    public void addGameModeActionListener(ActionListener actionListener) {
        for (JRadioButtonMenuItem button : radioButtonMenuItems) {
            button.addActionListener(actionListener);
        }
    }

    public ButtonGroup getModeGroup() {
        return modeGroup;
    }

}
