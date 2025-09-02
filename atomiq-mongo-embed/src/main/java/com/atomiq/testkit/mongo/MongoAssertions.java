package com.atomiq.testkit.mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import static com.mongodb.client.model.Filters.eq;
import static org.assertj.core.api.Assertions.assertThat;

public final class MongoAssertions {
  public static void hasDocument(MongoClient client, String db, String collection, String key, Object value) {
    MongoDatabase database = client.getDatabase(db);
    MongoCollection<Document> col = database.getCollection(collection);
    Document d = col.find(eq(key, value)).first();
    assertThat(d).isNotNull();
  }
}
