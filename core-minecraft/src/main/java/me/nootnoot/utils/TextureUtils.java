package me.nootnoot.utils;

import com.google.gson.*;

import java.net.*;
import java.net.http.*;
import java.util.*;

public class TextureUtils {
    private static final HttpClient CLIENT = HttpClient.newHttpClient();
    private static final Gson GSON = new Gson();

    public static String getUUID(String username) {
        try {
            HttpRequest req = HttpRequest.newBuilder(
                            URI.create("https://api.mojang.com/users/profiles/minecraft/" + username))
                    .GET().build();

            HttpResponse<String> res = CLIENT.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() != 200) return null;

            JsonObject json = GSON.fromJson(res.body(), JsonObject.class);
            return json.get("id").getAsString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static JsonObject getProfile(String uuid) {
        try {
            HttpRequest req = HttpRequest.newBuilder(
                            URI.create("https://sessionserver.mojang.com/session/minecraft/profile/" + uuid))
                    .GET().build();

            HttpResponse<String> res = CLIENT.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() != 200) return null;

            return GSON.fromJson(res.body(), JsonObject.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static JsonObject getTexturesProperty(String uuid) {
        JsonObject profile = getProfile(uuid);
        if (profile == null) return null;

        var arr = profile.getAsJsonArray("properties");
        if (arr == null || arr.size() == 0) return null;

        return arr.get(0).getAsJsonObject();
    }

    public static JsonObject getDecodedTextures(String uuid) {
        JsonObject prop = getTexturesProperty(uuid);
        if (prop == null) return null;

        String encoded = prop.get("value").getAsString();
        String decoded = new String(Base64.getDecoder().decode(encoded));

        return GSON.fromJson(decoded, JsonObject.class);
    }

    public static String getSkinURL(String uuid) {
        JsonObject textures = getDecodedTextures(uuid);
        if (textures == null) return null;

        return textures
                .getAsJsonObject("textures")
                .getAsJsonObject("SKIN")
                .get("url").getAsString();
    }

    public static String getCapeURL(String uuid) {
        JsonObject textures = getDecodedTextures(uuid);
        if (textures == null) return null;

        if (!textures.getAsJsonObject("textures").has("CAPE")) return null;

        return textures
                .getAsJsonObject("textures")
                .getAsJsonObject("CAPE")
                .get("url").getAsString();
    }

    public static byte[] getSkinImageBytes(String uuid) {
        try {
            String url = getSkinURL(uuid);
            if (url == null) return null;

            HttpRequest req = HttpRequest.newBuilder(URI.create(url)).GET().build();
            HttpResponse<byte[]> res = CLIENT.send(req, HttpResponse.BodyHandlers.ofByteArray());
            return res.body();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String crafatarSkin(String uuid) {
        return "https://crafatar.com/skins/" + uuid;
    }

    public static String crafatarAvatar(String uuid) {
        return "https://crafatar.com/avatars/" + uuid + "?size=256&overlay";
    }

    public static String crafatarHead(String uuid) {
        return "https://crafatar.com/renders/head/" + uuid + "?overlay";
    }

    public static String crafatarBody(String uuid) {
        return "https://crafatar.com/renders/body/" + uuid + "?overlay";
    }
}
