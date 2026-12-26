package com.blackmoss.lazycat.lang;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.common.data.LanguageProvider;
import org.jspecify.annotations.NonNull;

import java.util.Objects;

@SuppressWarnings("unused")
public abstract class LazyCatLanguageProvider extends LanguageProvider {
    private final String modid;
    private final String locale;

    public LazyCatLanguageProvider(PackOutput output, String modid, String locale) {
        super(output, Objects.requireNonNull(modid, "modid"), Objects.requireNonNull(locale, "locale"));
        if (modid.isBlank()) {
            throw new IllegalArgumentException("modid must not be blank");
        }
        this.modid = modid;
        this.locale = locale;
    }

    @Override
    public @NonNull String getName() {
        return "%s %s Language by Lazy Cat".formatted(modid, locale);
    }

    protected void addCreativeModeTab(CreativeModeTab tab, String translations) {
        Objects.requireNonNull(tab, "tab");
        Objects.requireNonNull(translations, "translations");
        Identifier key = BuiltInRegistries.CREATIVE_MODE_TAB.getKey(tab);
        if (key != null) {
            add("item_group." + key.toLanguageKey(), translations);
        }
    }

    protected void addTooltip(String tooltip, String translations) {
        Objects.requireNonNull(tooltip, "tooltip");
        add("tooltip.%s.%s".formatted(modid, tooltip), Objects.requireNonNull(translations, "translations"));
    }

    protected void addConfiguration(String configID, String translations) {
        Objects.requireNonNull(configID, "configID");
        add("%s.configuration.%s".formatted(modid, configID),
                Objects.requireNonNull(translations, "translations"));
    }

    protected void addContainer(String containerId, String translations) {
        Objects.requireNonNull(containerId, "containerId");
        add("container.%s.%s".formatted(modid, containerId),
                Objects.requireNonNull(translations, "translations"));
    }

    protected void addRecipeType(ResourceKey<RecipeType<?>> type, String translations) {
        Objects.requireNonNull(type, "type");
        add("recipe.type.%s.%s".formatted(modid, type.identifier().getPath()),
                Objects.requireNonNull(translations, "translations"));
    }

    protected void addEnchantment(String enchantmentId, String translations) {
        Objects.requireNonNull(enchantmentId, "enchantmentId");
        add("enchantment.%s.%s".formatted(modid, enchantmentId),
                Objects.requireNonNull(translations, "translations"));
    }
}
