package org.doansamquoc.views;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;

import org.doansamquoc.configs.Config;

import com.formdev.flatlaf.extras.FlatSVGIcon;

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

    private final int MODE_SIZE;
    private final int GAME_MODE;

    public Dashboard(int size) {
        SIZE = size;
        this.MODE_SIZE = Config.getInt("game.mode.size");
        this.GAME_MODE = Config.getInt("game.mode");
        initComponent();
        renderBoard();
    }

    private void initComponent() {
        this.setTitle("Tic Tac Toe - Win condition " + (SIZE < 5 ? SIZE : 5));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(new Dimension(680, 680));
        this.setMinimumSize(new Dimension(680, 680));
        this.setResizable(false);
        this.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);

        this.setIconImage(new FlatSVGIcon("/icons/logo.svg", 16, 16).getImage());
        JPanel centerPanel = new JPanel(new BorderLayout());

        boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(SIZE, SIZE, 5, 5));
        centerPanel.add(boardPanel, BorderLayout.CENTER);

        this.add(centerPanel, BorderLayout.CENTER);

        menuBar = getMyMenuBar();
        this.setJMenuBar(menuBar);

        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                resizeBoard();
            }
        });
    }

    private void resizeBoard() {
        if (boardPanel.getParent() == null)
            return;

        int containerWith = boardPanel.getParent().getWidth();
        int containerHeight = boardPanel.getParent().getHeight();

        int minSize = Math.min(containerWith, containerHeight);

        Dimension squareSize = new Dimension(minSize, minSize);
        boardPanel.setPreferredSize(squareSize);

        boardPanel.revalidate();
        boardPanel.getParent().revalidate();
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
        int buttonQuantity = SIZE * SIZE;
        buttons = new JButton[buttonQuantity];
        for (int i = 0; i < buttonQuantity; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 32));
            buttons[i].putClientProperty("index", i);
            buttons[i].setBackground(Color.DARK_GRAY);
            boardPanel.add(buttons[i]);
        }
    }

    public JButton[] getButtons() {
        return buttons;
    }

    public void addToggleButtonActionListener(ActionListener actionListener) {
        for (JButton button : buttons) {
            button.addActionListener(actionListener);
        }
    }

    public void addGameModeActionListener(ActionListener actionListener) {
        for (JRadioButtonMenuItem button : radioButtonMenuItems) {
            button.addActionListener(actionListener);
        }
    }

    public void addNewGameActionListener(ActionListener actionListener) {
        newGameItem.addActionListener(actionListener);
    }

    public void addExitGameActionListener(ActionListener actionListener) {
        exitItem.addActionListener(actionListener);
    }

    public void AddAboutActionListener(ActionListener actionListener) {
        aboutItem.addActionListener(actionListener);
    }

    public ButtonGroup getModeGroup() {
        return modeGroup;
    }

}
