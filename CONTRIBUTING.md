# Development and release checks

Run `mvn clean verify` with Java 21. Use only synthetic data. Never include database credentials, database dumps, real records or local db.properties in commits or screenshots.

## Optional local MySQL with Docker Compose

Use a recent Docker Compose v2 installation. Set MEDIFLOW_PASSWORD in your shell to a unique local development password. In PowerShell use `$env:MEDIFLOW_PASSWORD = [guid]::NewGuid().ToString('N')`. In Bash use `export MEDIFLOW_PASSWORD="$(openssl rand -hex 20)"`. Save this local password privately before closing the shell. The database keeps the original value when you restart it.

Run `docker compose up -d --wait db`. The first start loads database/schema.sql into a new named volume. Subsequent starts keep that volume and skip initialization. The database listens on loopback port 3307, leaving a normal port 3306 installation alone. The desktop GUI still runs on the host.

To use this optional database, create your local src/main/resources/db.properties from the example if you do not already have one. Keep any existing configuration backed up privately. Set db.username to mediflow and db.password to the actual local password. In db.url change localhost:3306 to 127.0.0.1:3307. Keep the remaining parameters. Stop the database with `docker compose down`, which preserves its named volume. Changing the password variable alone does not rotate an initialized database password.

## Pull requests

Describe the affected workflow and include test results. Use a separate commit for schema changes, document migration needs for existing volumes and check both Maven and MySQL workflows. The schema check exercises SQL directly on a disposable runner. It does not test the Swing interface.

## Before tagging a release

Verify startup, first login, registration, search and soft deactivation with synthetic records. Document the Java and MySQL versions, known limitations and any schema changes. Tag only a tested commit and exclude local files and credentials from releases.
