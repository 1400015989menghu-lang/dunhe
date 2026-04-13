# project-sync-dunhe recovered source

This directory is a source reconstruction from the running deployment on `47.93.101.245:2222`.

## What is included

- `src/main/java`: decompiled business source from `project-sync-dunhe-1.0.0.jar`
- `src/main/resources`: runtime configs and mapper XMLs recovered from the deployed `conf/` directory
- `vendor-src/`: decompiled internal dependency jars that the business jar imports
- `meta/`: extracted manifest, embedded Maven metadata, and mapper XML packaged inside the business jar
- `pom.xml`: original embedded module pom extracted from the jar

## Important caveats

- No full buildable source tree was found on the server. This is reconstructed from deployed artifacts.
- The extracted `pom.xml` references parent `com.cornucopia:outsourcing-project:1.0.0`, which was not present on the server, so the project is not expected to build as-is.
- `vendor-src/` contains sources from internal jars used by the app, but they are kept outside `src/main/java` to preserve provenance.
- `src/main/resources/application-prod.yml` is intentionally redacted. The original deployed config remains under `../artifacts/conf/`.

## Quick facts

- Main class: `com.cornucopia.DunHeApplication`
- Runtime basedir: `/qjyd/local/app/project-sync-dunhe`
- Spring app name: `project-sync-dunhe`
- Java package count recovered:
  - business jar: 45 `.java` files
  - internal dependency jars: 178 `.java` files

## Suggested next steps

1. Compare the recovered service classes with neighboring projects from the same vendor if you need missing parent pom or shared modules.
2. If you want a compilable project, recreate the missing parent pom and wire `vendor-src/` jars or their binaries as dependencies.
3. Treat files under `../artifacts/conf/` as sensitive operational material.
