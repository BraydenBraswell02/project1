package project1.view;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

import project1.controller.ButtonPressedListener;
import project1.controller.KeyPressedListener;
import project1.view.statepattern.GameState;
import project1.view.statepattern.GameStateInit;

public class AppWindow extends JFrame {

  private AppCanvas canvas = new AppCanvas();

  private GameState gameState;

  public static final String START_BUTTON   = "Start";
  public static final String PAUSE_BUTTON   = "Pause";
  public static final String RESTART_BUTTON = "Restart";
  public static final String EXIT_BUTTON    = "Exit";

  public JButton startPauseButton = new JButton(START_BUTTON);
  public JButton restartButton    = new JButton(RESTART_BUTTON);
  public JButton exitButton       = new JButton(EXIT_BUTTON);

  public void init() {

    setTitle("Snake Game");

    setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

    getContentPane().add(canvas, BorderLayout.CENTER);

    JPanel southPanel = new JPanel();

    southPanel.add(startPauseButton);
    southPanel.add(restartButton);
    southPanel.add(exitButton);

    getContentPane().add(southPanel, BorderLayout.SOUTH);

    ButtonPressedListener buttonPressedListener = new ButtonPressedListener();

    startPauseButton.addActionListener(buttonPressedListener);
    restartButton.addActionListener(buttonPressedListener);
    exitButton.addActionListener(buttonPressedListener);

    KeyPressedListener keyPressedListener = new KeyPressedListener();

    canvas.addKeyListener(keyPressedListener);
    canvas.setFocusable(true);
    canvas.requestFocusInWindow();

    startPauseButton.setFocusable(false);
    restartButton.setFocusable(false);
    exitButton.setFocusable(false);

    gameState = new GameStateInit(this);
  }

  public void goNextState() { gameState.goNext(); }

  public GameState getGameState() { return gameState; }

  public void setGameState(GameState gameState) { this.gameState = gameState; }

  public AppCanvas getCanvas() { return canvas; }
}
