# Project 02: Selenium Framework Ricepot - Context

## Project Overview
An enterprise-grade Selenium Java framework for automating Salesforce login functionalities.

## Core Tech Stack
- **Language**: Java 21
- **Build Tool**: Maven
- **Automation Tool**: Selenium WebDriver (Chrome)
- **Test Framework**: TestNG
- **Driver Management**: WebDriverManager
- **Design Pattern**: Page Object Model (POM) with PageFactory

## Key Constraints & Rules
- **Selectors**: ONLY use Xpath. No CSS, ID, Name, etc.
- **Wait Mechanism**: ONLY use WebDriverWait/Implicit waits. NO `Thread.sleep()`.
- **Coding Style**: No comments, no explanations in code, no bad practices.
- **Error Handling**: Robust exception handling in both POM and Test scripts.
- **Initialization**: Use `PageFactory` with `@FindBy`.

## Target Features
- Salesforce Login Page (`login.salesforce.com/?locale=in`)
- Functional tests for Valid Login.
- Functional tests for Invalid Login.
- UI verification.
- Remember Me functionality.
