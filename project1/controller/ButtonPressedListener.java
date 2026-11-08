package project1.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import project1.Main;
import project1.view.AppWindow;
import project1.view.statepattern.GameStateInit;

public class ButtonPressedListener implements ActionListener {

  @Override
  public void actionPerformed(ActionEvent e) {

    String action = e.getActionCommand();

    switch (action) {

      case AppWindow.START_BUTTON, AppWindow.PAUSE_BUTTON -> Main.app.window.goNextState();
      case AppWindow.RESTART_BUTTON -> Main.app.window.setGameState(new GameStateInit(Main.app.window));
      case AppWindow.EXIT_BUTTON    -> System.exit(0);
    }
  }
}
