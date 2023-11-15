```java
import java.util.*;
import java.nio.file.*;

class HW07 {
    static boolean PRINT_DEBUGGING_INFO = false;

    static HashMap<String, HashMap<Character, Integer>> buildFrequencyTables(String sourceText, int windowLength) {
        HashMap<String, HashMap<Character, Integer>> result = new HashMap<>();

        int length = sourceText.length();
        sourceText += sourceText.substring(0, windowLength);
        for (int i = 0; i < length; ++i) {
            String chunk = sourceText.substring(i, i + windowLength);
            char character = sourceText.charAt(i + windowLength);
            if (!result.containsKey(chunk)) {
                result.put(chunk, new HashMap<Character, Integer>());
            }
            HashMap<Character, Integer> frequencyTable = result.get(chunk);
            if (!frequencyTable.containsKey(character)) {
                frequencyTable.put(character, 0);
            }
            frequencyTable.put(character, frequencyTable.get(character) + 1);

            if (PRINT_DEBUGGING_INFO) {
                System.out.print("> " ); System.out.println(sourceText);
                System.out.print("> " ); for (int j = 0; j < i; ++j) System.out.print(" "); for (int j = 0; j < windowLength; ++j) System.out.print("-"); System.out.println("^");
                System.out.println("\nfrequencyTables = " + result + "\n");
            }
        }
        return result;
    }

    static char sampleFrequencyTable(HashMap<Character, Integer> frequencyTable) {
        int totalOccurencesAcrossAllCharacters; {
            totalOccurencesAcrossAllCharacters = 0;
            for (Character key : frequencyTable.keySet()) {
                totalOccurencesAcrossAllCharacters += frequencyTable.get(key);
            }
        }

        int i = getRandomInt(totalOccurencesAcrossAllCharacters);
        int cumm = 0;
        for (Character key : frequencyTable.keySet()) {
            cumm += frequencyTable.get(key);
            if (cumm > i) {
                return key;
            }
        }

        assert false;
        return '\0';
    }

    static String generateTextFromSeed(String seed, HashMap<String, HashMap<Character, Integer>> frequencyTables, int windowLength, int numberOfCharactersToGenerate) {
        // NOTE: Better to use StringBuilder, but let's not overcomplicate this homework.
        String buffer = seed;
        for (int i = 0; i < numberOfCharactersToGenerate; ++i) {
            String window = buffer.substring(i, i + windowLength);
            HashMap<Character, Integer> frequencyTable = frequencyTables.get(window);
            if (PRINT_DEBUGGING_INFO) {
                System.out.println(buffer);
                for (int j = 0; j < i; ++j) System.out.print(" "); for (int j = 0; j < windowLength; ++j) System.out.print("-"); System.out.println("^");
                System.out.println("\n> frequencyTables[\"" + window + "\"] = " + frequencyTable);
            }
            assert frequencyTable != null;
            char character = sampleFrequencyTable(frequencyTable);
            if (PRINT_DEBUGGING_INFO) {
                System.out.println("> randomly chose character \'" + character + "\' \n");
            }
            buffer += character;
        }
        return buffer.toString();
    }

    public static void main(String[] arguments) {
        // String sourceText = "aaaabbbb";
        // String sourceText = "bananas";
        // String sourceText = "red leather yellow leather ";
        String sourceText = readFileIntoString("HW07.java", false);

        int windowLength = 3;
        int numberOfCharactersToGenerate = 1000;
        String seed = sourceText.substring(0, windowLength);
        HashMap<String, HashMap<Character, Integer>> frequencyTables = buildFrequencyTables(sourceText, windowLength);
        // System.out.println(frequencyTables);
        String generatedText = generateTextFromSeed(seed, frequencyTables, windowLength, numberOfCharactersToGenerate);
        System.out.println(generatedText);
    }

    
    // return a random int in range [0, upperBoundExclusive)
    // e.g., getRandomInt(10) returns a random number from { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 }
    static int getRandomInt(int upperBoundExclusive) {
        return _random.nextInt(upperBoundExclusive);
    }
    
    // NOTE: As written, the behavior of getRandomInt(...)
    //       will be the same each time you run your program.
    //       To make it different each time...
    //       ...change "new Random(0)" -> "new Random()" below
    static Random _random = new Random(0);

    
    // Reads the contens of a file into a String and returns it.
    // removeExcessWhiteSpace=true condenses multiple spaces and newlines into a single space
    static String readFileIntoString(String fileName, boolean removeExcessWhiteSpace) {
        String result = null;
        try { result = new String(Files.readAllBytes(Paths.get(fileName))); }
        catch (Exception exception) { System.out.println(exception); assert false; }
        if (removeExcessWhiteSpace) { result = result.replaceAll("[ \n]+", " "); }
        return result;
    }
}
```