package TextToNum;

import java.util.HashMap;
import java.util.Map;

public enum NumbersGPT {
    A(1),
    ONE(1),
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7),
    EIGHT(8),
    NINE(9),
    TEN(10),
    ELEVEN(11),
    TWELVE(12),
    THIRTEEN(13),
    FOURTEEN(14),
    FIFTEEN(15),
    SIXTEEN(16),
    SEVENTEEN(17),
    EIGHTEEN(18),
    NINETEEN(19),
    TWENTY(20),
    THIRTY(30),
    FORTY(40),
    FIFTY(50),
    SIXTY(60),
    SEVENTY(70),
    EIGHTY(80),
    NINETY(90),
    HUNDRED(100),
    THOUSAND(1_000),
    MILLION(1_000_000);

    private final int value;

    NumbersGPT(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    // --- Fast lookup map instead of valueOf() ---
    private static final Map<String, NumbersGPT> LOOKUP = new HashMap<>();

    static {
        for (NumbersGPT n : values()) {
            LOOKUP.put(n.name(), n);
        }
    }

    public static NumbersGPT fromString(String word) {
        if (word == null) return null;
        return LOOKUP.get(word.toUpperCase());
    }

    // --- Translation helper ---
    public static int translateString(String word) {
        NumbersGPT n = fromString(word);
        if (n == null) {
            throw new IllegalArgumentException("Unknown number word: " + word);
        }
        return n.getValue();
    }

    // --- Main parsing logic ---
    public static int getNumInt(String[] input) {
        int total = 0;
        int current = 0;

        for (String raw : input) {
            if (raw == null || raw.isBlank()) continue;

            // Handle hyphenated words (e.g., "twenty-one")
            String[] parts = raw.replace("-", " ").toUpperCase().split("\\s+");
            for (String word : parts) {
                if (word.equals("AND")) continue; // Ignore 'and' gracefully

                int value = translateString(word);

                // Handle magnitude words
                if (value == 100) {
                    current *= 100;
                } else if (value == 1_000) {
                    total += current * 1_000;
                    current = 0;
                } else if (value == 1_000_000) {
                    total += current * 1_000_000;
                    current = 0;
                } else {
                    current += value;
                }
            }
        }
        return total + current;
    }
}