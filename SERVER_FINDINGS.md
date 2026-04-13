# Server findings

## Deployment evidence

- Host: `47.93.101.245:2222`
- User: `rd`
- Hostname after login: `openapi-dev-01`
- Running process:
  - Java command uses classpath mode, not a fat jar launch
  - Basedir: `/qjyd/local/app/project-sync-dunhe`
  - Main class: `com.cornucopia.DunHeApplication`

## Files confirmed on server

- `/qjyd/local/app/project-sync-dunhe/boot/project-sync-dunhe-1.0.0.jar`
- `/qjyd/local/app/project-sync-dunhe/conf/application.yml`
- `/qjyd/local/app/project-sync-dunhe/conf/application-prod.yml`
- `/qjyd/local/app/project-sync-dunhe/conf/logback-spring.xml`
- `/qjyd/local/app/project-sync-dunhe/conf/mapper/*.xml`
- `/qjyd/local/app/project-sync-dunhe/lib/outsourcing-support-framework-1.0.0.jar`
- `/qjyd/local/app/project-sync-dunhe/lib/outsourcing-support-entity-1.0.0.jar`
- `/qjyd/local/app/project-sync-dunhe/lib/outsourcing-support-dictionary-1.0.0.jar`
- `/qjyd/local/app/project-sync-dunhe/bin/bootstrap.sh`

## What was not found

- No `pom.xml`, `build.gradle`, `.git`, `src/main/java`, or `src/main/resources` corresponding to this app under `/qjyd/local`, `/home/rd`, `/opt`, or `/srv`
- No intact application source repository for `project-sync-dunhe`

## Embedded jar metadata

- Embedded module pom path:
  - `META-INF/maven/com.cornucopia/project-sync-dunhe/pom.xml`
- Embedded mapper resources present inside the business jar

## Artifact hashes

- `project-sync-dunhe-1.0.0.jar`
  - `be12f5da3ad1fe9dfb31cbd23891f001344bcc9d66c7d30b1a268cdffcfe05e9`
- `outsourcing-support-framework-1.0.0.jar`
  - `e5ef66175727224e16af596bab60f533e61770a4b31d35ee328a4c036848d098`
- `outsourcing-support-entity-1.0.0.jar`
  - `2bd3f73967620eaec73b6cf939c398049e2edf996d8b43e6d534c6930e6e35c6`
- `outsourcing-support-dictionary-1.0.0.jar`
  - `b5c65193188212ed79eaf4a6926eb9ad739cd32c261bace45fd10d77ca436335`
