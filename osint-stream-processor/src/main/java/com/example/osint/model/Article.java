
package com.example.osint.model;

import java.time.Instant;
import java.util.List;
import java.util.Set;

public class Article {
    private String id;          // stable hash of link+title
    private String title;
    private String link;
    private String source;
    private String body;
    private Instant publishedAt;
    private Set<String> entities; // simple flattened entities

    public Article() {}

    public Article(String id, String title, String link, String source, String body, Instant publishedAt, Set<String> entities) {
        this.id = id;
        this.title = title;
        this.link = link;
        this.source = source;
        this.body = body;
        this.publishedAt = publishedAt;
        this.entities = entities;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }
    public Instant getPublishedAt() { return publishedAt; }
    public void setPublishedAt(Instant publishedAt) { this.publishedAt = publishedAt; }
    public Set<String> getEntities() { return entities; }
    public void setEntities(Set<String> entities) { this.entities = entities; }
}
