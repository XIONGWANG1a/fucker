package fucker.management;

import fucker.enums.ChatColors;

import java.awt.*;
import java.io.File;

public class TargetManager extends PlayerFileManager {
    public TargetManager() {
        super(new File("./config/fucker/", "enemies.txt"), new Color(ChatColors.DARK_RED.toAwtColor()));
    }
}
