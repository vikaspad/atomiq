package com.atomiq.testkit.mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.List;

public final class MongoFixture {
  public static void insertDocs(MongoClient client, String db, String collection, List<Document> docs) {
    MongoDatabase database = client.getDatabase(db);
    MongoCollection<Document> col = database.getCollection(collection);
    col.insertMany(docs);
  }
}
