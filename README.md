# Smart Task Delegation & Approval System

This is a minimal runnable Spring Boot project that demonstrates a workflow automation system which assigns tasks based on delegation rules and performs SLA-based escalation.

## Run locally

1. Build: `mvn clean package`
2. Run: `mvn spring-boot:run` or `java -jar target/smart-delegation-0.0.1-SNAPSHOT.jar`

## Sample API

POST /api/tasks

Request JSON:
```
{
  "title": "Review indemnity clause",
  "description": "Please review wording",
  "createdBy": 1,
  "dueAt": "2025-09-20T10:00:00Z",
  "slaMinutes": 60
}
```

The project uses H2 in-memory DB and seeds sample users and delegation rules on startup.
