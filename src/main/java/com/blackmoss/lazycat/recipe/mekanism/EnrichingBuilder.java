package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ItemStackToItemStackRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;

import java.util.Objects;

@SuppressWarnings("unused")
public final class EnrichingBuilder extends AbstractMekanismRecipeBuilder<EnrichingBuilder> {
    private Object input;

    public EnrichingBuilder(RecipeContext context, Object result) {
        super(context, Objects.requireNonNull(result, "result"));
    }

    @Override
    protected EnrichingBuilder self() {
        return this;
    }

    @Override
    protected String defaultFolder() {
        return "enriching";
    }

    public EnrichingBuilder input(Object source) {
        this.input = Objects.requireNonNull(source, "input");
        return this;
    }

    @Override
    protected void validate() {
        if (input == null) {
            throw new IllegalStateException("requires an input");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceKey<Recipe<?>> key) {
        ItemStackToItemStackRecipeBuilder.enriching(itemIngredient(input), result()).save(output, key.identifier());
    }
}
