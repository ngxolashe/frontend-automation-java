# frontend-automation-java

This repository is a minimal Java/Selenium starter for frontend automation testing.

## What is included
- Maven project structure
- Selenium Java dependency
- Browser configuration support via system properties
- A basic WebDriver factory for Chrome, Firefox, and Edge
- No sample test is included so the team can start from a clean base

## Prerequisites
Install Java 21 and Maven before using the project.

## Quick start
From the SeleniumJavaTests directory, you can run:

```bash
mvn test
```

## Useful options
You can override the default target URL and browser:

```bash
mvn test -DbaseUrl=https://example.com -Dbrowser=chrome
```

## Notes
The goal is to give new team members a ready-to-use baseline with the dependencies and browser setup already prepared, while leaving the test design approach open for each person or team.
