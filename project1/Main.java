package project1;

import project1.controller.App;

public class Main {

  public static App app = new App();

  public static void main(String args[]) {

    app.init();

    app.run();
  }
}
