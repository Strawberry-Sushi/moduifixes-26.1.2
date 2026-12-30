package moduifixes;

import java.io.BufferedReader;
import java.util.HashMap;
import java.util.Map;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

/**
 * Stellaris sends its wiki pages from the server in English. A resource pack can replace a page per language with
 * assets/&lt;namespace&gt;/wiki/&lt;language&gt;/&lt;path&gt;.md.
 */
public final class WikiPages {
    private static final String STELLARIS = "org.exodusstudio.stellaris.common.data.wiki.";
    private static Map<Object, Object> original;

    private WikiPages() {
    }

    /** Remembers the pages that just arrived, then localizes them. */
    public static void synced() {
        original = null;
        apply();
    }

    @SuppressWarnings("unchecked")
    public static void apply() {
        try {
            Map<Object, Object> pages = (Map<Object, Object>) Class.forName(STELLARIS + "WikiMarkdownData")
                    .getField("ENTRY_PAGES").get(null);
            if (original == null) {
                original = new HashMap<>(pages);
            }
            var constructor = Class.forName(STELLARIS + "MarkdownPage").getConstructor(Identifier.class, String.class);
            Minecraft minecraft = Minecraft.getInstance();
            String language = minecraft.getLanguageManager().getSelected();
            for (var page : original.entrySet()) {
                Identifier id = (Identifier) page.getKey();
                var file = minecraft.getResourceManager().getResource(Identifier.fromNamespaceAndPath(
                        id.getNamespace(), "wiki/" + language + "/" + id.getPath() + ".md"));
                Object shown = page.getValue();
                if (file.isPresent()) {
                    try (BufferedReader reader = file.get().openAsReader()) {
                        shown = constructor.newInstance(id, reader.readAllAsString());
                    }
                }
                pages.put(id, shown);
            }
        } catch (Exception e) {
            ModUiFixes.LOGGER.warn("Could not localize the Stellaris wiki", e);
        }
    }
}
