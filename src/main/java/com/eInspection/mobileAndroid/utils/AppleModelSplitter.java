package com.eInspection.mobileAndroid.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AppleModelSplitter {
    private static final List<String> KNOWN_TOKENS = Arrays.asList(
            "Pro", "Max", "Mini", "Plus", "SE", "XS", "XR", "Ultra", "Air", "e"
                                                                  );
    private static final List<String> DEVICE_PREFIXES = Arrays.asList(
            "iPhone", "iPad", "iMac", "MacBook", "Watch"
                                                                     );

    public static String splitModelName(String input) {
        if (input == null || input.isEmpty()) return "";
        List<String> tokens = new ArrayList<>();
        // Step 1: Match known prefix (e.g., iPhone)
        String matchedPrefix = "";
        for (String prefix : DEVICE_PREFIXES) {
            if (input.startsWith(prefix)) {
                matchedPrefix = prefix;
                tokens.add(prefix);
                input = input.substring(prefix.length());
                break;
            }
        }
        // Step 2: Prepare sorted tokens (longest first)
        List<String> sortedTokens = new ArrayList<>(KNOWN_TOKENS);
        sortedTokens.sort((a, b) -> b.length() - a.length());
        // Step 3: Split remaining part
        while (!input.isEmpty()) {
            boolean matched = false;
            // Match digit sequences
            if (Character.isDigit(input.charAt(0))) {
                int i = 0;
                while (i < input.length() && Character.isDigit(input.charAt(i))) i++;
                tokens.add(input.substring(0, i));
                input = input.substring(i);
                matched = true;
                continue;
            }
            // Match known tokens
            for (String token : sortedTokens) {
                if (input.startsWith(token)) {
                    tokens.add(token);
                    input = input.substring(token.length());
                    matched = true;
                    break;
                }
            }
            // If no match found, treat remaining characters as-is and break
            if (!matched) {
                tokens.add(input);
                break;
            }
        }
        return String.join(" ", tokens);
    }
}
