
public class TypeConversion {
    public static void main(String[] args) {

        // Implicit Type Conversion
        int number = 25;
        double decimalNumber = number;

        // Explicit Type Conversion
        double value = 15.75;
        int convertedValue = (int) value;

        // Display results
        System.out.println("Integer value: " + number);
        System.out.println("Double value: " + decimalNumber);

        System.out.println("Decimal value: " + value);
        System.out.println("Converted integer value: " + convertedValue);
    }
}

