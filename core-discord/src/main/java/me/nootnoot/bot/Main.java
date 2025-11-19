package me.nootnoot.bot;

import lombok.*;
import me.nootnoot.bot.commands.*;
import net.dv8tion.jda.api.*;
import net.dv8tion.jda.api.entities.*;
import net.dv8tion.jda.api.interactions.commands.*;
import net.dv8tion.jda.api.interactions.commands.build.*;
import net.dv8tion.jda.api.requests.*;

public class Main {

    @Getter private static JDA jda;


    public static void main(String[] args) {
        jda = JDABuilder.createDefault("KEY_HERE (should probably config this)")
                .enableIntents(GatewayIntent.MESSAGE_CONTENT)
                .setActivity(Activity.watching("...."))
                .addEventListeners(new HiCommand())
                .build();

        try {
            jda.awaitReady();
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }


        // add commands here
        jda.updateCommands()
                .addCommands(Commands.slash("hi", "Say hello to the bot!")
                        .setDefaultPermissions(DefaultMemberPermissions.enabledFor(Permission.ADMINISTRATOR)))
                .queue();
    }
}
