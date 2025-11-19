package me.nootnoot.utils;

import java.io.*;
import java.util.Base64;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public final class SerializationUtils {

    private static final Gson GSON = new GsonBuilder().serializeNulls().create();

    private SerializationUtils() {}

    public static byte[] toBytes(Serializable obj) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(obj);
            return baos.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> T fromBytes(byte[] data) {
        try (ByteArrayInputStream bais = new ByteArrayInputStream(data);
             ObjectInputStream ois = new ObjectInputStream(bais)) {
            @SuppressWarnings("unchecked")
            T obj = (T) ois.readObject();
            return obj;
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static String toBase64(Serializable obj) {
        return Base64.getEncoder().encodeToString(toBytes(obj));
    }

    public static <T> T fromBase64(String base64) {
        return fromBytes(Base64.getDecoder().decode(base64));
    }

    public static void toFile(File file, Serializable obj) {
        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(toBytes(obj));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> T fromFile(File file) {
        try (FileInputStream fis = new FileInputStream(file)) {
            return fromBytes(fis.readAllBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean isSerializable(Object obj) {
        if (!(obj instanceof Serializable)) return false;
        try {
            toBytes((Serializable) obj);
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    public static String toJson(Object obj) {
        return GSON.toJson(obj);
    }

    public static <T> T fromJson(String json, Class<T> type) {
        return GSON.fromJson(json, type);
    }

    public static void toJsonFile(File file, Object obj) {
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(GSON.toJson(obj));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> T fromJsonFile(File file, Class<T> type) {
        try (FileReader reader = new FileReader(file)) {
            return GSON.fromJson(reader, type);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Gson gson() {
        return GSON;
    }
}


