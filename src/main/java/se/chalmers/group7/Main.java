package se.chalmers.group7;

import se.chalmers.group7.app.App;

public class Main {
  /**
   * Initializes the App and runs it.
   *
   * @see App
   */
  public static void main() {
    App app = new App(1200, 750, true);
    app.run();
  }
}
