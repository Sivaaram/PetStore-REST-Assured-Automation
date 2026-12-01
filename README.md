

# REST Assured API Automation Project

An API automation framework for testing the Swagger Petstore API using Java, Rest Assured, TestNG, and Maven. The project covers the Pet, Store, and User modules with reusable endpoint methods, request payload classes, and automated test cases.

## Tech Stack

- **Language:** Java
- **API Automation:** Rest Assured
- **Test Framework:** TestNG
- **Build Tool:** Maven
- **Test Data:** Java Faker
- **Assertions:** Hamcrest
- **Reporting:** ExtentReports
- **Logging:** Log4j2

## Project Structure

```text
REST_Assured_Project/
├── src/
│   └── test/
│       ├── java/
│       │   ├── api.endpoints/
│       │   │   ├── PetEndPoints.java
│       │   │   ├── Routes.java
│       │   │   ├── StoreEndPoints.java
│       │   │   └── UserEndPoints.java
│       │   ├── api.payload/
│       │   │   ├── Category.java
│       │   │   ├── Pet.java
│       │   │   ├── Store.java
│       │   │   └── User.java
│       │   ├── api.test/
│       │   │   ├── PetTests.java
│       │   │   ├── StoreTests.java
│       │   │   └── UserTests.java
│       │   └── api.utilities/
│       │       └── ExtentReportManager.java
│       └── resources/
│           └── log4j2.xml
├── reports/
├── test-output/
├── target/
├── pom.xml
└── test.xml
```

## Modules Covered

| Module | Test Coverage |
|---|---|
| Pet | Create, retrieve, update, and delete pet records; validate pet status and negative scenarios |
| Store | Create and retrieve orders, delete orders, check inventory, and test invalid order IDs |
| User | Create, retrieve, update, and delete users; test login, logout, and invalid usernames |

## Framework Design

- **Endpoint layer:** `PetEndPoints`, `StoreEndPoints`, and `UserEndPoints` contain reusable API request methods.
- **Routes:** `Routes.java` stores the API endpoint paths.
- **Payload layer:** Model classes represent request and response data.
- **Test layer:** TestNG classes contain the automated test scenarios and assertions.
- **Utilities:** `ExtentReportManager.java` supports test reporting.
- **Logging:** `log4j2.xml` configures logging.

## Test Scenarios

The project includes positive and negative API scenarios. Tests validate response status codes and relevant response data for the operations covered in each module.

Dynamic test data is generated using Java Faker where applicable. Since Swagger Petstore is a shared demo API, its data may be changed by other users; test results can depend on the service's current state.

## Prerequisites

- Java JDK
- Maven
- Git
- An IDE such as Eclipse or IntelliJ IDEA
- Internet access to reach the API

Verify your installations:

```bash
java -version
mvn -version
git --version
```

## Setup and Execution

1. Clone the repository:

   ```bash
   git clone https://github.com/Sivaaram/PetStore-REST-Assured-Automation.git
   ```

2. Open the project directory:

   ```bash
   cd REST_Assured_Project
   ```

3. Run the Maven test suite:

   ```bash
   mvn test
   ```

You can also import the project as a Maven project in your IDE and run the TestNG suite using `test.xml`.

## Test Reports

Test execution output is available through TestNG. ExtentReports support is included through `ExtentReportManager.java`; generated reports may be available in the `reports/` directory, depending on the report configuration.

## Author

** Sivaram | Software Test Engineer | QA Automation**

