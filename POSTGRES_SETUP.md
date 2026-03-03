# PostgreSQL Setup for Jira Tool

## Quick Start

### Option 1: Docker (Recommended)

```bash
# Start PostgreSQL container
docker run -d \
  --name jira-postgres \
  -e POSTGRES_USER=jira \
  -e POSTGRES_PASSWORD=jira123 \
  -e POSTGRES_DB=jira_db \
  -p 5432:5432 \
  -v ~/.openclaw/jira_data/postgres:/var/lib/postgresql/data \
  postgres:16-alpine

# Verify it's running
docker ps | grep jira-postgres
```

### Option 2: Homebrew PostgreSQL

```bash
# Install
brew install postgresql@16

# Start service
brew services start postgresql@16

# Create database
psql postgres -c "CREATE USER jira WITH PASSWORD 'jira123';"
psql postgres -c "CREATE DATABASE jira_db OWNER jira;"
psql postgres -c "GRANT ALL PRIVILEGES ON DATABASE jira_db TO jira;"
```

## Application Configuration

The app is configured to use PostgreSQL via `application-postgres.yml`.

### Activate PostgreSQL Profile

```bash
# Run with PostgreSQL profile
./mvnw spring-boot:run -Dspring-boot.run.profiles=postgres

# Or set environment variable
export SPRING_PROFILES_ACTIVE=postgres
./mvnw spring-boot:run
```

### Configuration Details

**File:** `src/main/resources/application-postgres.yml`

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/jira_db
    username: jira
    password: jira123
  jpa:
    hibernate:
      ddl-auto: validate  # Use 'create' for first run, then 'validate'
```

## Database Schema

### Tables

| Table | Purpose |
|-------|---------|
| `epics` | Products (Jira Tool, Mission Control, etc.) |
| `features` | Functional areas under epics |
| `issues` | Stories, Bugs, Tasks |
| `comments` | Issue comments |
| `issue_links` | Relationships between issues |

### Enums

- **status_type:** TODO, IN_PROGRESS, BLOCKED, DONE
- **priority_type:** LOW, MEDIUM, HIGH
- **issue_type:** STORY, BUG, TASK, EPIC

## Migration Strategy

1. **First Run:** `ddl-auto: create` - Creates schema from entities
2. **Subsequent Runs:** `ddl-auto: validate` - Validates against existing schema
3. **Flyway:** Migrations in `db/migration/` run automatically

## Data Persistence

- Docker: Data stored in `~/.openclaw/jira_data/postgres/`
- Homebrew: Data stored in `/opt/homebrew/var/postgresql@16/`

## Backup & Restore

```bash
# Backup
docker exec jira-postgres pg_dump -U jira jira_db > jira_backup.sql

# Restore
docker exec -i jira-postgres psql -U jira jira_db < jira_backup.sql
```

## Troubleshooting

### Permission Denied
```bash
# Fix Docker volume permissions
sudo chown -R $(whoami) ~/.openclaw/jira_data/postgres
```

### Connection Refused
```bash
# Check if PostgreSQL is running
docker ps | grep jira-postgres
# or
brew services list | grep postgresql
```

### Database Doesn't Exist
```bash
# Create manually
docker exec -it jira-postgres psql -U postgres -c "CREATE DATABASE jira_db;"
docker exec -it jira-postgres psql -U postgres -c "GRANT ALL PRIVILEGES ON DATABASE jira_db TO jira;"
```

## Switching Back to H2

For development/testing:

```bash
# Run without profile (defaults to H2)
./mvnw spring-boot:run
```

Or delete the `SPRING_PROFILES_ACTIVE` environment variable.
