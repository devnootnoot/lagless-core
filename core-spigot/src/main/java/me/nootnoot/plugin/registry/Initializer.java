package me.nootnoot.plugin.registry;

import lombok.*;
import org.bukkit.*;
import org.bukkit.command.*;
import org.bukkit.configuration.file.*;
import org.bukkit.craftbukkit.v1_20_R1.*;
import org.bukkit.entity.*;
import org.bukkit.event.*;
import org.bukkit.plugin.java.*;
import org.jetbrains.annotations.*;
import org.reflections.*;

import java.lang.reflect.*;
import java.util.*;

public class Initializer {
    private final JavaPlugin instance;
    private final String fullPackage;
    private final FileConfiguration config;

    public Initializer(JavaPlugin instance, String fullPackage) {
        this.instance = instance;
        this.fullPackage = fullPackage;
        this.config = instance.getConfig();
        initialize();
    }

    public Initializer(JavaPlugin instance, String fullPackage, FileConfiguration config){
        this.instance = instance;
        this.fullPackage = fullPackage;
        this.config = config;
        initialize();
    }



    public void initialize(){

        for(Class<?> clazz : getClasses()){
            String commandName = clazz.getDeclaredAnnotation(Registry.class).commandName();
            String[] aliases = clazz.getDeclaredAnnotation(Registry.class).aliases();
            RegistryType foundType = clazz.getDeclaredAnnotation(Registry.class).type();
            register(clazz, instance, foundType, commandName, aliases);
        }
    }

    public List<Class<?>> getClasses(){
        return new Reflections(fullPackage).getTypesAnnotatedWith(Registry.class).stream().toList();
    }

    public void clear(){
        for(Class<?> clazz : getClasses()){
            String commandName = clazz.getDeclaredAnnotation(Registry.class).commandName();
            String[] aliases = clazz.getDeclaredAnnotation(Registry.class).aliases();
            RegistryType foundType = clazz.getDeclaredAnnotation(Registry.class).type();
            unregister(clazz, instance, foundType, commandName, aliases);
        }
        HandlerList.unregisterAll(instance);
    }

    @SneakyThrows
    public void register(Class<?> clazz, JavaPlugin instance, RegistryType type, @Nullable String commandName, @Nullable String[] aliases){
        switch(type){
            case LISTENER -> instance.getServer().getPluginManager().registerEvents((Listener) clazz.getDeclaredConstructor().newInstance(), instance);
            case COMMAND -> {
                if(config.getBoolean("features." + commandName) || !(config.contains("features." + commandName))) {
                    Object object = clazz.getDeclaredConstructor().newInstance();
                    Command command = new Command(commandName) {
                        @Override
                        public boolean execute(@NotNull CommandSender sender, @NotNull String commandLabel, @NotNull String[] args) {
                            try {
                                Method method;

                                try{
                                    method = clazz.getDeclaredMethod("onCommand", CommandSender.class, Command.class, String.class, String[].class);
                                }catch(NoSuchMethodException e){
                                    method = clazz.getSuperclass().getDeclaredMethod("onCommand", CommandSender.class, Command.class, String.class, String[].class);
                                }
                                return (boolean) method.invoke(object, sender, this, commandLabel, args);
                            } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
                                throw new RuntimeException(e);
                            }
                        }

                        @Override
                        public @NotNull List<String> tabComplete(@NotNull CommandSender sender, @NotNull String alias, @NotNull String[] args) throws IllegalArgumentException {
                            try {
                                Method method;

                                try{
                                    method = clazz.getDeclaredMethod("onTabComplete",
                                            CommandSender.class, Command.class, String.class, String[].class);
                                }catch(NoSuchMethodException e){
                                    method = clazz.getSuperclass().getDeclaredMethod("onTabComplete",
                                            CommandSender.class, Command.class, String.class, String[].class);
                                }

                                List<String> completion = (List<String>) method.invoke(object, sender, this, alias, args);
                                if(completion == null){
                                    List<String> names = new ArrayList<>();

                                    String pre = args[args.length - 1];

                                    for (Player p : Bukkit.getOnlinePlayers()) {
                                        if (p.getName().toLowerCase().startsWith(pre.toLowerCase())) {
                                            names.add(p.getName());
                                        }
                                    }

                                    return names;
                                }
                                return completion;
                            } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    };
                    command.setAliases(Arrays.stream(aliases).toList());
                    Bukkit.getCommandMap().getKnownCommands().remove(fullPackage.split("\\.")[2]);
                    Bukkit.getCommandMap().getKnownCommands().remove(command.getName());
                    for(String s : command.getAliases()){
                        Bukkit.getCommandMap().getKnownCommands().remove(s);
                    }

                    Bukkit.getCommandMap().register(fullPackage.split("\\.")[2], command);

                    CraftServer craftServer = (CraftServer) Bukkit.getServer();
                    craftServer.syncCommands();


                }
            }
        }
    }

    @SneakyThrows
    public void unregister(Class<?> clazz, JavaPlugin instance, RegistryType type, @Nullable String commandName, @Nullable String[] aliases){
        switch(type){
//			case LISTENER -> HandlerList.unregisterAll((Listener) clazz.getDeclaredConstructor().newInstance());
            case COMMAND -> {
                if(commandName == null) return;

                PluginCommand pluginCommand = Bukkit.getPluginCommand(commandName);
                if(pluginCommand != null) {
                    pluginCommand.unregister(Bukkit.getCommandMap());
                }
                Bukkit.getCommandMap().getKnownCommands().remove(fullPackage.split("\\.")[2]);
                Bukkit.getCommandMap().getKnownCommands().remove(commandName);
                for(String s : aliases){
                    Bukkit.getCommandMap().getKnownCommands().remove(s);
                }


                for(String s : Bukkit.getCommandMap().getKnownCommands().keySet().stream().toList()){
                    if(s.contains(":")){
                        if(s.split(":")[1].equalsIgnoreCase(commandName) ||
                                Arrays.stream(aliases).toList().contains(s.split(":")[1])){
                            Bukkit.getCommandMap().getKnownCommands().remove(s);
                        }
                    }
                }



                CraftServer craftServer = (CraftServer) Bukkit.getServer();
                craftServer.syncCommands();
            }
        }
    }

}
