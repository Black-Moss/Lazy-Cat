package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.datagen.recipe.builder.CombinerRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;

import java.util.Objects;

@SuppressWarnings("unused")
public final class CombiningBuilder extends AbstractMekanismRecipeBuilder<CombiningBuilder> {
    private Object mainItem;
    private Object extra;

    public CombiningBuilder(RecipeContext context, Object result) {
        super(context, Objects.requireNonNull(result, "result"));
    }

    @Override
    protected CombiningBuilder self() {
        return this;
    }

    @Override
    protected String defaultFolder() {
        return "combining";
    }

    public CombiningBuilder mainItem(Object source) {
        this.mainItem = Objects.requireNonNull(source, "mainItem");
        return this;
    }

    public CombiningBuilder extra(Object source) {
        this.extra = Objects.requireNonNull(source, "extra");
        return this;
    }

    @Override
    protected void validate() {
        if (mainItem == null) {
            throw new IllegalStateException("requires a main item input");
        }
        if (extra == null) {
            throw new IllegalStateException("requires an extra input");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceKey<Recipe<?>> key) {
        CombinerRecipeBuilder.combining(itemIngredient(mainItem), itemIngredient(extra), result())
                .save(output, key.identifier());
    }
}
