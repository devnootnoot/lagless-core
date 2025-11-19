package me.nootnoot.plugin.storage;

import com.google.gson.reflect.*;

import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class JsonStorage<T> {
    private ConcurrentHashMap<String, T> objects = new ConcurrentHashMap<>();

    private final File dataFolder;
    private final String fileName;

    /**
     * Create a new json storage
     * @param dataFolder Usually the data folder of the plugin plus extension like /storage
     * @param fileName The name of the file, with .json extension.
     */
    public JsonStorage(File dataFolder, String fileName) {
        this.dataFolder = dataFolder;
        this.fileName = fileName;
    }

    public List<T> get(){
        try{
            load();
        }catch(IOException e){
            e.printStackTrace();
        }
        return new ArrayList<>(objects.values());
    }

    public void load() throws IOException {
        File f = new File(dataFolder, fileName);
        if (!f.exists()) {
            f.getParentFile().mkdirs();
            f.createNewFile();
        } else try (BufferedReader fileReader = new BufferedReader(new FileReader(f))) {
            ConcurrentHashMap<String, T> objectMap = me.nootnoot.plugin.storage.GsonFactory.getCompactGson().fromJson(fileReader, new TypeToken<ConcurrentHashMap<String, T>>() {
            }.getType());
            objects = Objects.requireNonNullElseGet(objectMap, ConcurrentHashMap::new);
        }
    }

    public void save() {
        File f = new File(dataFolder, fileName);
        try (FileWriter fileWriter = new FileWriter(f)) {
            fileWriter.write(me.nootnoot.plugin.storage.GsonFactory.getPrettyGson().toJson(objects));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void add(T obj){
        objects.put(UUID.randomUUID().toString(), obj);
    }

    public void remove(T obj){
        String id = null;
        for(String string : objects.keySet()){
            T a = objects.get(string);
            if(a.equals(obj)){
                id = string;
            }
        }
        if(id != null){
            objects.remove(id);
        }
    }
}
