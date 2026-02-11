package me.sevend.utils;

import com.hypixel.hytale.server.core.Message;

import java.awt.*;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Utility class for parsing color and formatting codes into Hytale {@link Message} objects.
 * <p>
 * Supports legacy-style formatting codes using {@code &}:
 * <ul>
 *     <li>{@code &0 - &f} → Standard colors</li>
 *     <li>{@code &#RRGGBB} → Hex colors</li>
 *     <li>{@code &l} → Bold</li>
 *     <li>{@code &o} → Italic</li>
 *     <li>{@code &m} → Monospace</li>
 *     <li>{@code &r} → Reset formatting</li>
 * </ul>
 *
 * <p>
 * This class is primarily used to convert configurable or dynamic
 * text (chat messages, scoreboards, UI elements) into styled
 * {@link Message} objects compatible with the Hytale API.
 * </p>
 */
public class ColorUtils {

    /**
     * Regex pattern matching supported color and formatting codes.
     */
    private static final Pattern CODE_PATTERN =
            Pattern.compile("&(#?[0-9a-fA-F]{6}|[0-9a-flomr])");

    /**
     * Mapping of legacy color codes to RGB colors.
     */
    private static final HashMap<String, Color> colorCodes = new HashMap<>();

    /**
     * Converts a formatted string containing {@code &}-style color and
     * formatting codes into a {@link Message}.
     *
     * <p>
     * Formatting state (color, bold, italic, monospace) is preserved
     * until changed or reset using {@code &r}.
     * </p>
     *
     * @param message the raw string containing formatting codes
     * @return a fully formatted {@link Message} instance
     */
    public static Message fromString(String message) {

        // Legacy color definitions
        colorCodes.put("&0", new Color(0, 0, 0));
        colorCodes.put("&1", new Color(0, 0, 170));
        colorCodes.put("&2", new Color(0, 170, 0));
        colorCodes.put("&3", new Color(0, 170, 170));
        colorCodes.put("&4", new Color(170, 0, 0));
        colorCodes.put("&5", new Color(170, 0, 170));
        colorCodes.put("&6", new Color(255, 170, 0));
        colorCodes.put("&7", new Color(170, 170, 170));
        colorCodes.put("&8", new Color(85, 85, 85));
        colorCodes.put("&9", new Color(85, 85, 255));
        colorCodes.put("&a", new Color(85, 255, 85));
        colorCodes.put("&b", new Color(85, 255, 255));
        colorCodes.put("&c", new Color(255, 85, 85));
        colorCodes.put("&d", new Color(255, 85, 255));
        colorCodes.put("&e", new Color(255, 255, 85));
        colorCodes.put("&f", new Color(255, 255, 255));

        Message fullMessage = Message.raw("");

        int lastIndex = 0;

        // Current formatting state
        Color currentColor = Color.WHITE;
        boolean boldActive = false;
        boolean italicActive = false;
        boolean monoActive = false;

        // Parse formatting codes
        for (Matcher matcher = CODE_PATTERN.matcher(message); matcher.find(); lastIndex = matcher.end()) {

            // Append text before the formatting code
            if (matcher.start() > lastIndex) {
                String text = message.substring(lastIndex, matcher.start());
                if (!text.isEmpty()) {
                    fullMessage.insert(
                            Message.raw(text)
                                    .color(currentColor)
                                    .bold(boldActive)
                                    .italic(italicActive)
                                    .monospace(monoActive)
                    );
                }
            }

            String code = matcher.group().toLowerCase();

            // Hex color support
            if (code.startsWith("&#")) {
                try {
                    currentColor = Color.decode(code.substring(1));
                } catch (NumberFormatException ignored) {
                    // Invalid hex color, safely ignored
                }
            } else {
                // Reset
                int type = switch (code) {
                    case "&l" -> 0; // Bold
                    case "&o" -> 1; // Italic
                    case "&m" -> 2; // Monospace
                    default -> 3;
                };

                switch (type) {
                    case 0 -> boldActive = true;
                    case 1 -> italicActive = true;
                    case 2 -> monoActive = true;
                    case 3 -> {
                        currentColor = Color.WHITE;
                        boldActive = false;
                        italicActive = false;
                        monoActive = false;
                    }
                    default -> currentColor = colorCodes.getOrDefault(code, currentColor);
                }
            }
        }

        // Append remaining text
        if (lastIndex < message.length()) {
            fullMessage.insert(
                    Message.raw(message.substring(lastIndex))
                            .color(currentColor)
                            .bold(boldActive)
                            .italic(italicActive)
                            .monospace(monoActive)
            );
        }

        return fullMessage;
    }
}