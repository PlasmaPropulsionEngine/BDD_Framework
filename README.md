# BDD Blog API Automation Framework

A robust **API Automation Framework** built using **Java**, **Rest Assured**, **Cucumber BDD**, **JUnit**, **Maven**, and **Allure Reporting** for testing Blog Application REST APIs.

---

# Table of Contents

- Project Overview
- Technology Stack
- Framework Architecture
- Project Structure
- Features Covered
- Design Pattern
- Prerequisites
- Installation
- Project Setup
- Running Tests
- Running Individual Feature Files
- Test Reports
- Framework Components
- Configuration
- Logging
- Best Practices Used
- Future Enhancements

---

# Project Overview

This project automates the REST APIs of a Blog Application using Behavior Driven Development (BDD).

The framework is designed to be:

- Easy to maintain
- Reusable
- Scalable
- Modular
- Data-driven
- Suitable for CI/CD integration

The framework validates different modules of the Blog API like:

- User Registration
- User Login
- Create Posts
- View Posts
- API Response Validation
- Authentication Flow

---

# Technology Stack

| Technology | Purpose |
|------------|----------|
| Java 8 | Programming Language |
| Maven | Build Tool |
| Rest Assured | API Automation |
| Cucumber | BDD Framework |
| JUnit | Test Execution |
| Jackson | JSON Serialization |
| POJO Classes | Request & Response Mapping |
| Allure Report | Reporting |
| Log4j | Logging |

---

# Framework Architecture

```
Feature Files
      │
      ▼
Step Definitions
      │
      ▼
Test Context
      │
      ▼
Utility Classes
      │
      ▼
Rest Assured
      │
      ▼
Blog REST APIs
```

The framework follows layered architecture to separate:

- Test Scenarios
- Business Logic
- API Calls
- Utilities
- Test Data
- Reports

---

# Project Structure

```
BDD_blogAppFramework
│
├── src
│   ├── main
│   │
│   ├── java
│   │      ├── pojo_requests
│   │      └── pojo_responses
│   │
│   └── test
│
│       ├── java
│       │
│       ├── context
│       │      ├── ScenarioContext.java
│       │      └── TestContext.java
│       │
│       ├── cucumber
│       │      └── Options
│       │              └── TestRunner.java
│       │
│       ├── hooks
│       │      ├── LoginHook.java
│       │      ├── PostHook.java
│       │      └── CategoryHook.java
│       │
│       ├── resources
│       │      ├── Utils.java
│       │      ├── APIResources.java
│       │      ├── TestDataBuild.java
│       │      └── globalData.properties
│       │
│       └── stepDefinitions
│              ├── LoginStepDefinition.java
│              ├── RegisterStepDefinition.java
│              ├── CommonSteps.java
│              ├── PreLoginPostStepDefinition.java
│              └── PostLoginPostStepDefinition.java
│
│
├── features
│      ├── login.feature
│      ├── register.feature
│      ├── pre_login.feature
│      └── post_login.feature
│
├── allure-results
├── logs
├── imageUpload
├── pom.xml
└── README.md
```

---

# Features Covered

## User Registration

- Register new user
- Validate successful registration
- Validate response status
- Validate response body

---

## Login Module

- Login with valid credentials
- Login response validation
- Authentication token validation

---

## Post Module

- Create Post
- View Post
- Validate post data
- Validate API responses

---

## Common Validations

- Status Code Validation
- Response Body Validation
- Header Validation
- Authentication Validation

---

# Design Pattern Used

The framework follows multiple design principles.

## 1. BDD Design

Feature File

↓

Step Definition

↓

Utilities

↓

Rest Assured

↓

API

---

## 2. POJO Model

JSON Request

↓

POJO Class

↓

Rest Assured

↓

JSON Response

↓

POJO Response Class

---

## 3. Context Sharing

TestContext

↓

ScenarioContext

↓

Step Definitions

This helps share data across multiple step definitions.

---

# Prerequisites

Install the following before running the project:

- Java JDK 8+
- Maven
- Eclipse or IntelliJ IDEA
- Git
- Allure Command Line

Verify installation

```
java -version

mvn -version
```

---

# Installation

Clone the project

```
git clone <repository-url>
```

Navigate into project

```
cd BDD_blogAppFramework
```

Install dependencies

```
mvn clean install
```

---

# Project Setup

Import as

```
Existing Maven Project
```

Allow Maven to download all dependencies.

Wait until project build completes.

---

# Running Tests

Run complete suite

```
mvn test
```

Clean and execute

```
mvn clean test
```

---

# Running Feature Files

Run using TestRunner

```
TestRunner.java
```

or

Execute individual feature file from IDE.

---

# Running Specific Tags

Example

```
@Login

@Register

@Post
```

Run

```
mvn test -Dcucumber.filter.tags="@Login"
```

---

# Reports

## Cucumber Report

Generated after execution.

---

## Allure Report

Generate report

```
allure serve allure-results
```

or

```
allure generate allure-results --clean
```

Open report

```
allure open
```

---

# Framework Components

## Feature Files

Contains business-readable scenarios.

Example

```
Feature:
Scenario:
Given
When
Then
```

---

## Step Definitions

Contains Java implementation for each step.

Responsibilities

- API Calls
- Assertions
- Data Preparation

---

## Hooks

Executed before/after scenarios.

Examples

- Authentication setup
- Cleanup
- Initialization

---

## Utilities

Utility classes provide

- Request Specification
- Response Specification
- Common Methods
- Property Reading

---

## API Resources

Stores all API endpoints in a centralized location.

Benefits

- No hardcoded URLs
- Easy maintenance

---

## Test Data Builder

Creates reusable request payloads.

Advantages

- Less duplicate code
- Easy updates
- Better readability

---

## POJO Classes

Used for

- Request serialization
- Response deserialization

Benefits

- Type safety
- Cleaner code
- Easy validation

---

## Context Classes

### TestContext

Stores shared objects.

### ScenarioContext

Shares runtime values between steps.

---

# Configuration

Configuration is maintained in

```
globalData.properties
```

Typically includes

- Base URL
- Environment
- Authentication
- Timeouts

---

# Logging

Logs are generated inside

```
logs/
```

Logs help identify

- Request
- Response
- Exceptions
- Execution Flow

---

# Maven Dependencies

Main dependencies include

- Rest Assured
- Cucumber Java
- Cucumber JUnit
- JUnit
- Jackson
- Allure
- Log4j

---

# Best Practices Used

✔ BDD Framework

✔ Reusable Utilities

✔ Centralized Configuration

✔ POJO Mapping

✔ Context Sharing

✔ Hook Implementation

✔ Modular Design

✔ Maven Project Structure

✔ Reporting

✔ Logging

✔ API Resource Centralization

✔ Clean Code Practices

---

# Future Enhancements

- Jenkins CI/CD Integration
- GitHub Actions
- Docker Support
- Parallel Execution
- Database Validation
- Extent Reports
- Email Reports
- Environment Profiles
- Retry Mechanism
- Swagger Integration
- Data-driven Testing using Excel
- API Schema Validation

---

# Author

**Karan Salve**

API Automation Engineer

Technologies:

- Java
- Rest Assured
- Cucumber BDD
- Maven
- JUnit
- Allure Reporting
- API Automation Framework Development

---

# License

This project is intended for learning, API automation practice, and interview preparation.

---
