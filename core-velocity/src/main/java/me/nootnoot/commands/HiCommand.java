package me.nootnoot.commands;

import com.velocitypowered.api.command.*;
import net.kyori.adventure.text.*;

public class HiCommand implements SimpleCommand {
    @Override
    public void execute(Invocation invocation) {
        invocation.source().sendMessage(Component.text("hello!"));
    }
}
