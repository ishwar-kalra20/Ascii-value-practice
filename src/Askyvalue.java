
public class Askyvalue {
    public static void main(String[] args) {
        // 1. ASCII values of each character in a String
        String word = "Hello";
        System.out.println("ASCII values of the string \"" + word + "\":");
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            int ascii = (int) ch;
            System.out.println(ch + " = " + ascii);
        }

        System.out.println();

        // 2. ASCII of Integer digits
        int number = 123;
        String numStr = Integer.toString(number);
        System.out.println("ASCII values of the integer " + number + ":");
        for (int i = 0; i < numStr.length(); i++) {
            char ch = numStr.charAt(i);
            int ascii = (int) ch;
            System.out.println(ch + " = " + ascii);
        }

        System.out.println();

        // 3. ASCII of Float digits (including dot)
        float decimal = 45.67f;
        String floatStr = Float.toString(decimal);
        System.out.println("ASCII values of the float " + decimal + ":");
        for (int i = 0; i < floatStr.length(); i++) {
            char ch = floatStr.charAt(i);
            int ascii = (int) ch;
            System.out.println(ch + " = " + ascii);
        }
    }
}
