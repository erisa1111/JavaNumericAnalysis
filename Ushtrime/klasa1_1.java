package ushtrime;

public class klasa1_1 {
	public static void main(String[] args) {
        String originalNumber = "1234.56789";

        String modifiedNumber1 = modifyNumber(originalNumber, 1, true);
        String modifiedNumber2 = modifyNumber(originalNumber, 2, false);
        String modifiedNumber3 = modifyNumber(originalNumber, 3, true);

        System.out.println("Original Number: " + originalNumber);
        System.out.println("Modified Number (1 character, round up): " + modifiedNumber1);
        System.out.println("Modified Number (2 characters, no round): " + modifiedNumber2);
        System.out.println("Modified Number (3 characters, round up): " + modifiedNumber3);
    }

    public static String modifyNumber(String originalNumber, int charactersToRemove, boolean roundUp) {
        int length = originalNumber.length();

        if (length >= charactersToRemove) {
            int index = length - charactersToRemove;
            char charToRemove = originalNumber.charAt(index);

            // Check if the character to remove is a digit
            if (Character.isDigit(charToRemove)) {
                int digit = Character.getNumericValue(charToRemove);

                if (roundUp && digit >= 5) {
                    // Increment the preceding character
                    char precedingChar = originalNumber.charAt(index - 1);
                    int precedingDigit = Character.getNumericValue(precedingChar);
                    precedingDigit++;
                    char newPrecedingChar = (char) (precedingDigit + '0');

                    // Create the modified string
                    String modifiedString = originalNumber.substring(0, index - 1) + newPrecedingChar
                            + originalNumber.substring(index - charactersToRemove + 1);
                    return modifiedString;
                }
            }
        }

        // If no modifications were made, return the original string
        return originalNumber;
    }

}
