package com.blackmoss.lazycat.api.recipe;

import com.blackmoss.lazycat.api.LazyIngredient;
import net.fabricmc.fabric.api.datagen.v1.recipe.FabricRecipeOutput;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.impl.datagen.FabricDataGenHelper;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.ImpossibleTrigger;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Recipe;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.stream.Stream;

public final class RecipeContext {
    private final HolderLookup.Provider registries;
    private final HolderGetter<Item> items;
    private final RecipeOutput output;
    private final String modid;

    private RecipeContext(
            HolderLookup.Provider registries,
            HolderGetter<Item> items,
            RecipeOutput output,
            String modid) {
        this.registries = registries;
        this.items = items;
        this.output = output;
        this.modid = modid;
    }

    public static RecipeContext of(
            HolderLookup.Provider registries,
            RecipeOutput output,
            String modid) {
        Objects.requireNonNull(registries, "registries");
        Objects.requireNonNull(output, "output");
        Objects.requireNonNull(modid, "modid");
        if (modid.isBlank()) {
            throw new IllegalArgumentException("modid must not be blank");
        }
        return new RecipeContext(
                registries,
                registries.lookupOrThrow(Registries.ITEM),
                output,
                modid);
    }

    public HolderLookup.Provider registries() {
        return this.registries;
    }

    public HolderGetter<Item> items() {
        return items;
    }

    public RecipeOutput output() {
        return output;
    }

    public String modid() {
        return modid;
    }

    public RecipeOutput conditional(RecipeOutput output, ResourceCondition... conditions) {
        Objects.requireNonNull(output, "output");
        Objects.requireNonNull(conditions, "conditions");
        if (conditions.length == 0) {
            return output;
        }
        return new ConditionalRecipeOutput(output, conditions.clone());
    }

    public LazyIngredient ingredient(Object source) {
        return LazyIngredient.from(source);
    }

    public String id(Object source) {
        return LazyIngredient.from(source).label();
    }

    @SuppressWarnings("deprecation")
    public Criterion<?> has(Object source) {
        Objects.requireNonNull(source, "source");
        LazyIngredient ingredient = LazyIngredient.from(source);
        if (ingredient.tag().isPresent()) {
            return InventoryChangeTrigger.TriggerInstance.hasItems(
                    ItemPredicate.Builder.item().of(items, ingredient.tag().get()));
        }
        var first = ingredient.resolve(items).items().findFirst();
        if (first.isPresent()) {
            return InventoryChangeTrigger.TriggerInstance.hasItems(
                    ItemPredicate.Builder.item().of(items, first.get().value()));
        }
        return impossible();
    }

    public Criterion<?> impossible() {
        return CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance());
    }

    @SuppressWarnings("UnstableApiUsage")
    private record ConditionalRecipeOutput(RecipeOutput delegate,
                                           ResourceCondition[] conditions) implements RecipeOutput, FabricRecipeOutput {
        @Override
        public void accept(@NonNull ResourceKey<Recipe<?>> key,
                           @NonNull Recipe<?> recipe,
                           @Nullable AdvancementHolder advancement) {
            FabricDataGenHelper.addConditions(recipe, conditions);
            delegate.accept(key, recipe, advancement);
        }

        @Override
        public Advancement.@NonNull Builder advancement() {
            return delegate.advancement();
        }

        @Override
        public <S> @NonNull HolderGetter<S> lookup(
                @NonNull ResourceKey<? extends Registry<? extends S>> registryKey) {
            return delegate.lookup(registryKey);
        }

        @Override
        @SuppressWarnings("deprecation")
        public <S> @NonNull Stream<Holder.Reference<S>> listContextElements(
                @NonNull ResourceKey<? extends Registry<? extends S>> registryKey) {
            return delegate.listContextElements(registryKey);
        }

        @Override
        public @NonNull Identifier getRecipeIdentifier(@NonNull Identifier recipeId) {
            return delegate.getRecipeIdentifier(recipeId);
        }
    }
}
