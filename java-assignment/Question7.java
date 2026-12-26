public class Question_7__________TypeConversion {
    public static void main(String[] args) {
        // An int value can be assigned to a double automatically.
        int wholeNumber = 25;
        double doubleNumber = wholeNumber;

        // Casting converts a decimal value to an int.
        // The decimal part is removed; it is not rounded.
        double decimalNumber = 19.85;
        int convertedInteger = (int) decimalNumber;

        System.out.println("Integer value = " + wholeNumber);
        System.out.println("Double value after assignment = " + doubleNumber);
        System.out.println("Original decimal value = " + decimalNumber);
        System.out.println("Decimal value after casting to int = " + convertedInteger);
    }
}
