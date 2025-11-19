package me.nootnoot.api;

import me.nootnoot.entities.*;
import me.nootnoot.managers.*;

import java.util.*;

public class CosmeticsAPI {

    public enum EmoteType {
        HAPPY,
        SAD,
        ANGRY
    }

    public enum Trail {
        HEARTS,
        SPIRAL,
        CIRCLE,
    }

    public static void enableEmote(UUID player, EmoteType type) {
        // probably store something in mongodb & redis and enable it?
        RedisManager.set("enabled_emote", player.toString() + "-" + type.toString());
    }


    public static void enableTrail(UUID player, Trail trail) {
        // probably store something in mongodb & redis and enable it?
        RedisManager.set("enabled_trail", player.toString() + "-" + trail.toString());

    }

    public static void unlockEmote(UUID player, EmoteType type) {
        DocumentWrapper wrapper = new DocumentWrapper();
        wrapper.append("_id", player.toString());
        wrapper.append("type", type.toString());
        MongoManager.save("unlocked_emotes", player.toString(), wrapper);
    }

    // same for trails and pets and gadgets etc... not 100% sure how you want to do this, but this is the template
}
