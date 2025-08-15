# Payment Application

This is a simple command-line application for managing and paying bills. It allows a user to manage their funds, handle various bills, and process payments.

## Features

*   **Fund Management**: Add funds to your account.
*   **Bill Management**: Create, update, delete, and view bills.

## Requirements

*   Java 8 or higher
*   Apache Maven 3.6 or higher

## Getting Started

### 1. Setup
To get started, you first need to download the project dependencies and install the project locally. You can do this using the `setup` command in the Makefile.

```bash
make setup
```

### 2. Compile
To compile the project, run the following command:

```bash
make compile
```

### 3. Run Tests
To ensure everything is working correctly, run the test suite:

```bash
make test
```

### 4. Package the Application
Package the application into a single executable JAR file:

```bash
make package
```

### 5. Run the Application
Finally, run the application using the following command:

```bash
make run
```
Alternatively, you can run the JAR file directly:
```bash
java -jar target/payment-app-1.0.0-jar-with-dependencies.jar
```

**Note**: Dates must be in `dd/MM/yyyy` format.

## Makefile Targets

The `Makefile` provides several commands to simplify the development workflow:

*   `make all`: The default command. Packages the application.
*   `make setup`: Downloads all dependencies and installs the project locally.
*   `make compile`: Compiles the project source code.
*   `make test`: Runs the unit tests.
*   `make package`: Packages the application into an executable JAR.
*   `make run`: Runs the application.
*   `make clean`: Removes all build artifacts from the `target` directory.
