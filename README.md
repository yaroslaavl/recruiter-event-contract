# Recruiter Event Contract

This Maven library contains the Avro contracts shared by Recruiter App services. The services use its generated Java classes when sending and receiving Kafka events.

## What's inside

- `src/main/avro/common`: shared records for notification data and chat creation requests.
- `src/main/avro/events`: notification, chat creation, and chat creation result events.
- `src/main/java/app/eventcontract/util/AvroRecordFields.java`: a small helper that copies the top-level fields of an Avro record into a Java map.

The Maven Avro plugin generates Java classes in `target/generated-sources/avro` under the `org.yaroslaavl.eventcontract.avro` package. Edit the `.avsc` files, then rebuild the library; do not edit generated classes.

## Build and install locally

Java 21 is required. From this directory, run:

```powershell
.\mvnw.cmd clean install
```

For macOS or Linux, use `./mvnw` instead of `.\mvnw.cmd`. `install` puts the JAR in your local Maven repository so the services can use it.

Add this dependency to a service's `pom.xml`:

```xml
<dependency>
    <groupId>org.yaroslaavl</groupId>
    <artifactId>recruiter-event-contract</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

This library defines contracts only. Each service configures its own Kafka Avro serializer, deserializer, and Schema Registry URL.
