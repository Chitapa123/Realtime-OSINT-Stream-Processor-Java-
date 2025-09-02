# Realtime OSINT Stream Processor (Java)

Ingest public RSS feeds, extract entities, and index for fast search using **Spring Boot + Lucene**.
No IoT hardware required.

## Quick start
1. **Requirements:** Java 17+, Maven 3.9+
2. Run:
```bash
mvn spring-boot:run
```
3. Endpoints:
- `POST /api/ingest/run` – trigger ingestion now
- `GET  /api/search?q=<query>` – search articles (Lucene syntax supported)
- `GET  /api/entities/top?limit=20` – top extracted entities
- `GET  /api/articles/{id}` – fetch single article by ID
- `GET  /api/health` – health check

By default, a cron job runs every 10 minutes to ingest from example feeds (see `application.properties`).

## Config
- `osint.indexDir` – Lucene index directory (default `./data/index`)
- `osint.feeds` – comma-separated RSS/Atom URLs
- `osint.ingest.cron` – cron for scheduled ingest (Spring cron format)

## Notes
- NER defaults to a **lightweight regex-based** extractor (names, places, orgs, dates). You can plug in OpenNLP models later by dropping them into `src/main/resources/models/` and toggling `NerService` to use them.
- This project keeps everything local (no Elasticsearch needed).

## Build a runnable jar
```bash
mvn -DskipTests package
java -jar target/osint-stream-processor-0.1.0.jar
```

## Example queries
- `/api/search?q=Zimbabwe`
- `/api/search?q=title:Embassy AND body:statement`
- `/api/search?q=org:United%20Nations` (after ingest)
