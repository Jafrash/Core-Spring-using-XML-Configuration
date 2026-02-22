# Core Spring - Expense Tracker

A Spring Framework application demonstrating dependency injection and bean configuration using XML-based configuration.

## Features

- XML-based Spring configuration
- Dependency injection with constructor arguments
- Payment service abstraction (UPI and Debit Card)
- Expense tracking functionality

## Prerequisites

- Java 21
- Maven

## Dependencies

- Spring Context 7.0.3

## Running the Application

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="org.example.Main"
```

## Usage

The application prompts for a payment method:
- Enter `1` for UPI
- Enter `2` for Debit Card

It then processes three expenses: rent, electricity bill, and grocery bill.
