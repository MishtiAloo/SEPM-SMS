# Testing Guide for Student Management System (SMS)

This guide covers how to run all tests for the Student Management System project.

## Prerequisites

- Java 17
- Maven 3.6+
- Docker (for integration testing with containers)

## Test Structure

The project includes **32 comprehensive tests** across two categories:

### 📋 Unit Tests (19 tests)

Fast isolated tests using Mockito mocks - no database required.

- **UserServiceTest** (10 tests) - User registration, authentication, CRUD operations
- **CourseServiceTest** (6 tests) - Course management, assignments
- **DepartmentServiceTest** (3 tests) - Department operations

### 🔗 Integration Tests (13 tests)

Full Spring context tests using H2 in-memory database.

- **AuthIntegrationTest** (4 tests) - Login, signup, security flows
- **StudentIntegrationTest** (4 tests) - Student dashboard, role access
- **TeacherIntegrationTest** (5 tests) - Teacher dashboard, course management

## Running Tests

### 1. Run All Tests

```bash
mvn test
```

### 2. Run Only Unit Tests (only)

```bash
mvn test -Dtest="**.*ServiceTest"
```

### 3. Run Only Integration Tests

```bash
mvn test -Dtest="**.*IntegrationTest"
```

### 4. Run Specific Test Class

```bash
mvn test -Dtest="UserServiceTest"
```

### 5. Run Tests with Coverage

```bash
mvn test jacoco:report
# View coverage report: target/site/jacoco/index.html
```

### 6. Run Tests in Docker Container

```bash
# Build and test in isolated container
docker build -t sms-test .
docker run --rm sms-test mvn test

# Or use multi-stage build for testing
docker build --target test -t sms-test-stage .
```

## Test Configuration

### Test Database

Tests use **H2 in-memory database** (configured in `src/test/resources/application-test.properties`):

```properties
spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1
spring.jpa.hibernate.ddl-auto=create-drop
```

### Security Testing

Integration tests use Spring Security Test utilities:

- `@WithMockUser` for role-based testing
- CSRF protection testing
- Authentication flows

## CI/CD Pipeline

Tests run automatically on:

- **Push to main branch**
- **Pull requests**

GitHub Actions workflow (`.github/workflows/ci.yml`):

1. Sets up JDK 17
2. Runs all tests with Maven
3. Builds Docker image (only if tests pass)

## Debugging Failed Tests

### View Detailed Output

```bash
mvn test -X  # Debug mode
mvn test -Dmaven.surefire.debug  # Enable debugging
```

### Run Single Test Method

```bash
mvn test -Dtest="UserServiceTest#registerUser_shouldSaveUser"
```

### Check Test Reports

After running tests, view detailed reports:

- **Surefire reports**: `target/surefire-reports/`
- **Console output**: `target/surefire-reports/TEST-*.xml`

## Mock vs Integration Testing

| Test Type             | Database            | Speed  | Purpose                     |
| --------------------- | ------------------- | ------ | --------------------------- |
| **Unit Tests**        | Mocked repositories | Fast   | Business logic validation   |
| **Integration Tests** | H2 in-memory        | Slower | End-to-end workflow testing |

## Common Test Commands

```bash
# Clean and test
mvn clean test

# Skip tests during build
mvn package -DskipTests

# Test with specific profile
mvn test -Dspring.profiles.active=test

# Parallel test execution
mvn test -T 1C  # Use 1 thread per core
```

## Test Data

Integration tests automatically:

- Create fresh H2 database for each test
- Set up test departments, users, and courses
- Clean up after each test method

No manual database setup required! 🎉

## Troubleshooting

### Port Conflicts

If integration tests fail with port conflicts:

```properties
# src/test/resources/application-test.properties
server.port=0  # Use random available port
```

### Memory Issues

For large test suites:

```bash
export MAVEN_OPTS="-Xmx1024m -XX:MaxPermSize=256m"
mvn test
```

## IDE Integration

### IntelliJ IDEA

- Right-click test class → "Run"
- Use built-in test runner for debugging

### VS Code

- Install "Test Runner for Java" extension
- Use Test Explorer panel

### Eclipse

- Right-click test → "Run As" → "JUnit Test"
- View results in JUnit view

---

**Happy Testing! 🧪✅**
