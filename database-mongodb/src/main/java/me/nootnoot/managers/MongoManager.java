package me.nootnoot.managers;

import com.mongodb.client.*;
import com.mongodb.client.model.*;
import me.nootnoot.entities.*;
import org.bson.*;

public class MongoManager {
    private static MongoClient client;
    private static MongoDatabase database;

    private MongoManager() {}

    public static void init(String uri, String dbName) {
        client = MongoClients.create(uri);
        database = client.getDatabase(dbName);
    }

    public static MongoCollection<Document> collection(String name) {
        return database.getCollection(name);
    }

    public static void save(String collection, String id, DocumentWrapper wrapper) {
        Document doc = toMongo(wrapper);
        collection(collection).replaceOne(
                Filters.eq("_id", id),
                doc.append("_id", id),
                new ReplaceOptions().upsert(true)
        );
    }

    public static DocumentWrapper load(String collection, String id) {
        return fromMongo(collection(collection).find(Filters.eq("_id", id)).first());
    }

    public static void delete(String collection, String id) {
        collection(collection).deleteOne(Filters.eq("_id", id));
    }

    public static FindIterable<Document> find(String collection, DocumentWrapper queryWrapper) {
        Document query = toMongo(queryWrapper);
        return collection(collection).find(query);
    }

    public static MongoIterable<String> listCollections() {
        return database.listCollectionNames();
    }

    public static void close() {
        client.close();
    }

    public static Document toMongo(DocumentWrapper wrapper) {
        return new Document(wrapper.raw());
    }

    public static DocumentWrapper fromMongo(Document doc) {
        DocumentWrapper wrapper = new DocumentWrapper();
        doc.forEach(wrapper::append);
        return wrapper;
    }
}
