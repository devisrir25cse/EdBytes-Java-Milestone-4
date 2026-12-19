import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * EdBytes practice pack: safe file parsing with exceptions.
 */
class DeliveryReader {
    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "deliveries.txt";
        System.out.println("Reading " + fileName + " (fictional practice data)");

        List<String> lines;

        try {
            lines = Files.readAllLines(Path.of(fileName));
        } catch (IOException e) {
            System.out.println("Unable to read file: " + fileName);
            System.out.println("Please check whether the file exists.");
            return;
        }

        int acceptedCount = 0;
        int totalQuantity = 0;
        int lineNumber = 0;

        List<String> rejected = new ArrayList<>();

        for (String line : lines) {
            lineNumber++;

            if (line.isBlank() || line.trim().startsWith("#")) {
                continue;
            }

            try {
                int quantity = parseQuantity(line, lineNumber);
                acceptedCount++;
                totalQuantity += quantity;

                System.out.println("Accepted line " + lineNumber + ": " + line);

            } catch (NumberFormatException e) {
                rejected.add("Line " + lineNumber + ": Invalid number in quantity.");

            } catch (InvalidQuantityException e) {
                rejected.add("Line " + lineNumber + ": " + e.getMessage());

            } catch (IllegalArgumentException e) {
                rejected.add("Line " + lineNumber + ": " + e.getMessage());
            }
        }

        System.out.println("\nDelivery Report");
        System.out.println("Accepted lines: " + acceptedCount);
        System.out.println("Total accepted quantity: " + totalQuantity);

        System.out.println("\nRejected lines:");

        if (rejected.isEmpty()) {
            System.out.println("No rejected lines.");
        } else {
            for (String reason : rejected) {
                System.out.println(reason);
            }
        }
    }

    static int parseQuantity(String line, int lineNumber)
            throws InvalidQuantityException {

        String[] parts = line.split(",", -1);

        if (parts.length != 3 ||
                parts[0].trim().isEmpty() ||
                parts[1].trim().isEmpty() ||
                parts[2].trim().isEmpty()) {
            throw new IllegalArgumentException("Expected exactly three fields: id,item,quantity.");
        }

        int quantity = Integer.parseInt(parts[2].trim());

        if (quantity <= 0) {
            throw new InvalidQuantityException(lineNumber, quantity);
        }

        return quantity;
    }
}