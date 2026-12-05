package org.cryosarcticv;

public class Launcher {
    public static void main(String[] args) {
        Main main = new Main();
        main.setShowSettings(true);
        main.setDisplayStatView(true);
        main.setDisplayFps(true);
        main.start();
    }
}
