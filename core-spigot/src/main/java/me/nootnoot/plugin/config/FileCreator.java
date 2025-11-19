package me.nootnoot.plugin.config;

import lombok.*;
import org.bukkit.configuration.*;
import org.bukkit.configuration.file.*;
import org.bukkit.plugin.java.*;

import java.io.*;

public abstract class FileCreator {

	@Getter
	private final String configName;

	@Getter
	protected YamlConfiguration config = new YamlConfiguration();

	private final JavaPlugin instance;

	private final String path;

	public FileCreator(String path, String configName, JavaPlugin instance){
		this.configName = configName;
		this.instance = instance;
		this.path = path;

		try{
			createFiles(path);
		}catch(IOException e){
			e.printStackTrace();
		}
	}

	@Getter private File configF;

	public void saveFile(){
		try {
			config.save(configF);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}


	private void createFiles(String path) throws IOException {
		configF = new File(instance.getDataFolder().getAbsolutePath() + path, configName + ".yml");

		if(!configF.exists()){
			configF.getParentFile().mkdirs();
			String replaced = path.replaceFirst("/", "");
			instance.saveResource(replaced + "/" + configName + ".yml", false);
		}

		try{
			config.load(configF);
		}catch(IOException | InvalidConfigurationException e){
			e.printStackTrace();
		}
	}

	public void reload(String path) {
		saveFile();
		configF = new File(instance.getDataFolder().getAbsolutePath() + path, configName + ".yml");
		try {
			config.load(configF);
		} catch (IOException | InvalidConfigurationException e) {
			e.printStackTrace();
		}
	}

	public void reload() {
		saveFile();
		configF = new File(instance.getDataFolder().getAbsolutePath() + path, configName + ".yml");
		try {
			config.load(configF);
		} catch (IOException | InvalidConfigurationException e) {
			e.printStackTrace();
		}
	}

}
