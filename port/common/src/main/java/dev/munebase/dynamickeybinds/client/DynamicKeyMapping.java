package dev.munebase.dynamickeybinds.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.munebase.dynamickeybinds.model.DisplaySpec;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import dev.munebase.dynamickeybinds.util.LegacyKeyCodes;
import java.util.HashMap;
import java.util.Map;

/**
 * KeyMapping with optional dynamic display metadata.
 */
public class DynamicKeyMapping extends KeyMapping {
    private static final Map<String, Category> CATEGORIES = new HashMap<>();
    private DisplaySpec displaySpec;

    private static Category category(String category) {
        if (category.equals("misc")) return Category.MISC;
        var id = Identifier.tryParse(category);
        if (id == null) return Category.MISC;
        if (!category.contains(":")) id = Identifier.fromNamespaceAndPath("dynamickeybinds", id.getPath());
        var resolved = id;
        return CATEGORIES.computeIfAbsent(category, ignored -> Category.register(resolved));
    }

    public DynamicKeyMapping(String id, int keyCode, String category, DisplaySpec displaySpec) {
        super("key." + id, InputConstants.Type.KEYBOARD, LegacyKeyCodes.toNative(keyCode), category(category));
        this.displaySpec = displaySpec == null ? DisplaySpec.empty() : displaySpec;
    }

    public DisplaySpec getDisplaySpec() {
        return displaySpec;
    }

    public void setDisplaySpec(DisplaySpec displaySpec) {
        this.displaySpec = displaySpec == null ? DisplaySpec.empty() : displaySpec;
    }
}
