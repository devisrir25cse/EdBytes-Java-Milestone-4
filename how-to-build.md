# EdBytes Java Development – Milestone 4

## Project Title
Safe File Parsing with Exceptions

## Description
This project reads fictional delivery records from a text file and processes them safely using Java exception handling.

## Technologies Used
- Java JDK 17+
- Java NIO Files
- Exception Handling
- ArrayList

## Features
- Reads deliveries.txt line by line.
- Handles missing files without displaying stack traces.
- Skips blank lines and comments.
- Detects invalid numbers and missing fields.
- Uses a custom InvalidQuantityException.
- Displays accepted and rejected delivery records.
- Calculates total accepted quantity.

## Files
1. delivery_reader.java
2. invalid_quantity_exception.java
3. deliveries.txt
4. how-to-build.md
5. output.txt
6. missing-file-output.txt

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
- Missing file handled successfully.

## Learning Outcome
I learned Java file handling, exception handling, custom exceptions, and how to validate input data safely.