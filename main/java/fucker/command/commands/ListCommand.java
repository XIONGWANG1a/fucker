package fucker.command.commands;

import fucker.fucker;
import fucker.command.Command;
import fucker.module.Module;
import fucker.util.ChatUtil;

import java.util.ArrayList;
import java.util.Arrays;

public class ListCommand extends Command {
    public ListCommand() {
        super(new ArrayList<>(Arrays.asList("list", "l", "modules", "fucker")));
    }

    @Override
    public void runCommand(ArrayList<String> args) {
        if (!fucker.moduleManager.modules.isEmpty()) {
            ChatUtil.sendFormatted(String.format("%sModules:&r", fucker.clientName));
            for (Module module : fucker.moduleManager.modules.values()) {
                ChatUtil.sendFormatted(String.format("%s»&r %s&r", module.isHidden() ? "&8" : "&7", module.formatModule()));
            }
        }
    }
}
