
# REST Assured API Automation Framework

A Java-based API automation framework built using REST Assured, TestNG, and Maven. This framework validates REST APIs, performs response assertions, and generates detailed HTML execution reports using Extent Reports.

## Project Overview

The framework automates API testing for the DummyJSON API.

It covers:
- User API testing
- Product API testing
- Authentication API testing
- Cart API testing
- Request and response validation
- Positive and negative scenarios
- HTML test reporting

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| REST Assured 5.5.6 | API automation |
| TestNG 7.11.0 | Test execution |
| Maven 3.9.11 | Build management |
| Extent Reports 5.1.2 | HTML reporting |
| Hamcrest 3.0 | Assertions |
| Jackson | JSON processing |
| Git & GitHub | Version control |

## Project Architecture

REST-Assured-API-Automation-Framework
|
|-- pom.xml
|-- README.md
|-- testng.xml
|
|-- src
    |
    |-- main
    |   |-- java
    |       |-- com
    |           |-- api
    |               |-- endpoints
    |               |-- payloads
    |               |-- utils
    |
    |-- test
        |-- java
        |   |-- com
        |       |-- api
        |           |-- base
        |           |-- tests
        |           |-- listeners
        |
        |-- resources
            |-- config.properties
            |-- testdata

## API Test Coverage

| Module | Test Cases |
|---|---:|
| User APIs | 3 |
| Product APIs | 4 |
| Authentication APIs | 3 |
| Cart APIs | 4 |
| **Total** | **14** |

## Framework Features

- Reusable BaseTest class
- Centralized API endpoints
- External configuration management
- Request specification builder
- Request and response logging
- JSON response validation
- Path and query parameter handling
- Positive and negative API testing
- TestNG annotations and execution priorities
- Extent HTML reporting
- Sensitive password and token masking

## How to Run the Project

### Prerequisites

- Java JDK 21
- Maven 3.9+
- Eclipse or VS Code

### Clone Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Navigate to Project

```bash
cd REST-Assured-API-Automation-Framework
```

### Execute All Tests

```bash
mvn clean test
```

### Generate HTML Report

After successful execution, open:

```text
test-output/ExtentReport.html
```

## Test Execution Results

Latest verified execution:

- Total Tests: 14
- Passed: 14
- Failed: 0
- Errors: 0
- Skipped: 0

Build Status: SUCCESS

## API Under Test

DummyJSON API

https://dummyjson.com

## Author

Sajid Abbas

QA Automation Engineer

Skills: Java | REST Assured | Selenium | TestNG | Maven | API Testing

GitHub: https://github.com/sajid786005
