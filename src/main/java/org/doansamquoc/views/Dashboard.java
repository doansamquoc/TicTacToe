package org.doansamquoc.views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame {
    private JPanel boardPanel;
    private JMenuBar menuBar;

    private JButton[] buttons;
    private final int SIZE;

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

    private static JMenuBar getMyMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu gameMenu = getGameMenu();
        JMenu helpMenu =getHelpMenu();
        menuBar.add(gameMenu);
        menuBar.add(helpMenu);
        return menuBar;
    }

    private static JMenu getHelpMenu() {
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        helpMenu.add(aboutItem);
        return helpMenu;
    }

    private static JMenu getGameMenu() {
        JMenu gameMenu = new JMenu("Game");
        JMenu modeMenu = new JMenu("Mode");
        JMenuItem newGameItem = new JMenuItem("New Game");
        JMenuItem exitItem = new JMenuItem("Exit");

        JRadioButtonMenuItem mode3x3 = new JRadioButtonMenuItem("3 x 3", true);
        JRadioButtonMenuItem mode4x4 = new JRadioButtonMenuItem("4 x 4");
        JRadioButtonMenuItem mode5x5 = new JRadioButtonMenuItem("5 x 5");
        JRadioButtonMenuItem mode6x6 = new JRadioButtonMenuItem("6 x 6");
        JRadioButtonMenuItem mode7x7 = new JRadioButtonMenuItem("7 x 7");

        ButtonGroup modeGroup = new ButtonGroup();
        modeGroup.add(mode3x3);
        modeGroup.add(mode4x4);
        modeGroup.add(mode5x5);
        modeGroup.add(mode6x6);
        modeGroup.add(mode7x7);

        modeMenu.add(mode3x3);
        modeMenu.add(mode4x4);
        modeMenu.add(mode5x5);
        modeMenu.add(mode6x6);
        modeMenu.add(mode7x7);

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
}
