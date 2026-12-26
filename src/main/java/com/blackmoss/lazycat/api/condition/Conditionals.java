package com.blackmoss.lazycat.api.condition;

import com.blackmoss.lazycat.api.LazyIdentifier;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

import java.util.Objects;

final class Conditionals {
    static ResourceCondition modLoaded(String modid) {
        Objects.requireNonNull(modid, "modid");
        if (modid.isBlank()) {
            throw new IllegalArgumentException("modid must not be blank");
        }
        return ResourceConditions.allModsLoaded(modid);
    }

    static ResourceCondition not(ResourceCondition condition) {
        return ResourceConditions.not(Objects.requireNonNull(condition, "condition"));
    }

    static ResourceCondition or(ResourceCondition... conditions) {
        Objects.requireNonNull(conditions, "conditions");
        if (conditions.length == 0) {
            throw new IllegalArgumentException("At least one condition is required");
        }
        for (ResourceCondition condition : conditions) {
            Objects.requireNonNull(condition, "conditions contains null");
        }
        return ResourceConditions.or(conditions);
    }

    static ResourceCondition itemExists(Identifier id) {
        Objects.requireNonNull(id, "item");
        return ResourceConditions.registryContains(Registries.ITEM, id);
    }

    static ResourceCondition tagEmpty(TagKey<Item> tag) {
        return ResourceConditions.not(tagPopulated(Objects.requireNonNull(tag, "tag")));
    }

    static ResourceCondition tagPopulated(TagKey<Item> tag) {
        return ResourceConditions.tagsPopulated(tag);
    }

    static Identifier itemId(Object source) {
        Objects.requireNonNull(source, "item");
        return switch (source) {
            case ItemLike item -> itemId(item);
            case Identifier id -> id;
            case ResourceKey<?> key -> key.identifier();
            case Holder<?> holder -> itemId(holder);
            case String text -> text.contains(":")
                    ? Identifier.parse(text)
                    : Identifier.withDefaultNamespace(text);
            default -> throw new IllegalArgumentException("Unsupported item source: " + source.getClass().getName());
        };
    }

    private static Identifier itemId(ItemLike item) {
        return LazyIdentifier.getItemIdentifier(item);
    }

    private static Identifier itemId(Holder<?> holder) {
        return holder.unwrapKey()
                .map(ResourceKey::identifier)
                .orElseThrow(() -> new IllegalStateException("Item holder has no registry key"));
    }
}
