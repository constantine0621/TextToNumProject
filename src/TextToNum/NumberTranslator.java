package TextToNum;

public class NumberTranslator {

    public static int translateWord(String word) {
        NumbersGPT n = NumbersGPT.fromString(word);

        if (n == null) {
            throw new IllegalArgumentException("Unknown number word: " + word);
        }
        return n.getValue();
    }

    public static int getNumInt(String[] input) {
        int total = 0;
        int current = 0;

        for (String raw : input) {
            if (raw == null || raw.isBlank()) continue;

            // Handle hyphenated words ("twenty-one")
            String[] parts = raw.replace("-", " ").toUpperCase().split("\\s+");
            for (String word : parts) {
                if (word.equals("AND")) continue; // Ignore 'and'

                int valueOfWord = translateWord(word);

                // Handle magnitude
                if (valueOfWord == 100) {
                    current *= 100;
                } else if (valueOfWord == 1_000) {
                    total += current * 1_000;
                    current = 0;
                } else if (valueOfWord == 1_000_000) {
                    total += current * 1_000_000;
                    current = 0;
                } else {
                    current += valueOfWord;
                }
            }
        }
        return total + current;
    }
}
