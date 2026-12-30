package moduifixes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import net.minecraft.locale.Language;

/**
 * Translates hardcoded English through lang keys "moduifixes.text.&lt;english&gt;".
 * "{}" in the English stands for a variable part; the translation refers to them as {} in order, or {0}, {1}.
 */
public final class Text {
    private static final String PREFIX = "moduifixes.text.";
    private static final int CACHE_LIMIT = 4096;
    private static final Pattern SLOT = Pattern.compile("\\{(\\d?)}");

    private static Language loaded;
    private static final Map<String, String> exact = new HashMap<>();
    private static final List<Template> templates = new ArrayList<>();
    private static final Map<String, String> cache = new HashMap<>();

    private record Template(Pattern pattern, String translation, int literalLength) {
    }

    private Text() {
    }

    public static synchronized String tr(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        Language language = Language.getInstance();
        if (language != loaded) {
            load(language);
        }
        String hit = exact.get(text);
        if (hit != null) {
            return hit;
        }
        hit = cache.get(text);
        if (hit == null) {
            hit = match(text);
            if (cache.size() >= CACHE_LIMIT) {
                cache.clear();
            }
            cache.put(text, hit);
        }
        return hit;
    }

    private static void load(Language language) {
        loaded = language;
        exact.clear();
        templates.clear();
        cache.clear();
        language.getLanguageData().forEach((key, value) -> {
            if (!key.startsWith(PREFIX)) {
                return;
            }
            String english = key.substring(PREFIX.length());
            if (!english.contains("{}")) {
                exact.put(english, value);
                return;
            }
            StringBuilder regex = new StringBuilder();
            String[] parts = english.split("\\{}", -1);
            for (int i = 0; i < parts.length; i++) {
                if (i > 0) {
                    regex.append("(.*?)");
                }
                regex.append(Pattern.quote(parts[i]));
            }
            templates.add(new Template(Pattern.compile(regex.toString(), Pattern.DOTALL), value,
                    english.replace("{}", "").length()));
        });
        // the most specific template wins
        templates.sort((a, b) -> b.literalLength - a.literalLength);
    }

    private static String match(String text) {
        for (Template template : templates) {
            Matcher m = template.pattern.matcher(text);
            if (!m.matches()) {
                continue;
            }
            Matcher slot = SLOT.matcher(template.translation);
            StringBuilder out = new StringBuilder();
            int next = 0;
            while (slot.find()) {
                int index = slot.group(1).isEmpty() ? next++ : Integer.parseInt(slot.group(1));
                String part = index < m.groupCount() ? m.group(index + 1) : "";
                slot.appendReplacement(out, Matcher.quoteReplacement(exact.getOrDefault(part, part)));
            }
            slot.appendTail(out);
            return out.toString();
        }
        return text;
    }
}
