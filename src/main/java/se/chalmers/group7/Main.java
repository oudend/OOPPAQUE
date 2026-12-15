package se.chalmers.group7;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import se.chalmers.group7.core.App;

public class Main {
  public static void main(String args[]) {
    App app = new App(1200, 750, true);
    app.run();
  }
}
