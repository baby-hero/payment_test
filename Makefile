# Makefile for the Bill Payment Application

# Variables
JAR_FILE := target/payment-app-1.0.0-jar-with-dependencies.jar

# Phony targets prevent conflicts with files of the same name.
.PHONY: all setup compile test package run clean

# The default target executed when you run `make`.
all: package

# Target to download dependencies and set up the project.
setup:
	@echo ">>> Downloading dependencies and setting up project..."
	@mvn install

# Target to compile the source code.
compile:
	@echo ">>> Compiling source code..."
	@mvn compile

# Target to run all tests.
test:
	@echo ">>> Running unit tests..."
	@mvn test

# Target to package the application into an executable JAR.
# This depends on 'compile' to ensure code is compiled first.
package: compile
	@echo ">>> Packaging application into an executable JAR..."
	@mvn package

# Target to run the application.
# This depends on 'package' to ensure the JAR is built.
run: package
	@echo ">>> Running the application..."
	@java -jar $(JAR_FILE)

# Target to clean up build artifacts.
clean:
	@echo ">>> Cleaning project..."
	@mvn clean
