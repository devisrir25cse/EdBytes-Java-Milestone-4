# EdBytes Java Development – Milestone 4

## Project Title
Safe File Parsing with Exceptions

## Description
A Java application that reads fictional delivery records from a text file, validates the data, and handles errors using exception handling.

## Technologies Used
- Java (JDK 17+)
- Java NIO Files
- Exception Handling
- ArrayList

## Features
- Reads deliveries.txt file.
- Handles missing files with a friendly message.
- Skips blank lines and comments.
- Detects invalid numbers and missing fields.
- Uses a custom InvalidQuantityException.
- Displays accepted and rejected records.
- Calculates total accepted quantity.

## Project Files
- delivery_reader.java
- invalid_quantity_exception.java
- deliveries.txt
- how-to-build.md
- output.txt
- missing-file-output.txt

## Compile
javac invalid_quantity_exception.java delivery_reader.java

## Run
java DeliveryReader

## Missing File Test
java DeliveryReader missing.txt

## Test Results
- Accepted lines: 5
- Total accepted quantity: 99
- Rejected lines: 4
- Missing file test: Passed

## Learning Outcome
Learned Java file handling, input validation, custom exceptions, and exception handling.
