public class Start {
    public static void main(String[] args) {
        // Parsing String to different wrapper classes
        byte byteObj = Byte.parseByte("10");
        short shortObj = Short.parseShort("100");
        int intObj = Integer.parseInt("5000");
        long longObj = Long.parseLong("100000");
        float floatObj = Float.parseFloat("12.34");
        double doubleObj = Double.parseDouble("123.456");
        boolean boolObj = Boolean.parseBoolean("true");
        Character charObj = 'A';  // Character does not have parseChar()

        // Displaying parsed values
        System.out.println("Parsed Byte: " + byteObj);
        System.out.println("Parsed Short: " + shortObj);
        System.out.println("Parsed Integer: " + intObj);
        System.out.println("Parsed Long: " + longObj);
        System.out.println("Parsed Float: " + floatObj);
        System.out.println("Parsed Double: " + doubleObj);
        System.out.println("Parsed Boolean: " + boolObj);
        System.out.println("Character: " + charObj);

        // Arithmetic operations after parsing
        int sum = intObj + shortObj;
        double product = floatObj * doubleObj;
        System.out.println("Sum (Integer + Short): " + sum);
        System.out.println("Product (Float * Double): " + product);

    }
}
