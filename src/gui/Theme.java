package gui;

import java.awt.*;

public final class Theme {
    public static Color MAIN_THEME = new Color(36, 60, 70);
    public static Color BACKGROUND = new Color(76, 112, 117);
    public static Color BACKGROUND_TINT = new Color(49, 94, 101);
    public static Color FONT_COLOR = Color.WHITE;
    private static boolean regularThemeOn = true;

    public static final Font BODY = new Font("Arial", Font.PLAIN, 25);
    public static final Font TITLE = new Font("Arial", Font.BOLD, 60);
    public static final Font BODY_LARGE = new Font("Arial", Font.PLAIN, 40);


    public static void switchTheme() {
        if (regularThemeOn) {
            MAIN_THEME = new Color(255, 128, 0);
            BACKGROUND = Color.WHITE;
            BACKGROUND_TINT = new Color(255, 178, 102);
            FONT_COLOR = Color.BLACK;
            regularThemeOn = false;
        } else {
            MAIN_THEME = new Color(36, 60, 70);
            BACKGROUND = new Color(76, 112, 117);
            BACKGROUND_TINT = new Color(49, 94, 101);
            FONT_COLOR = Color.WHITE;
            regularThemeOn = true;
        }
    }
}