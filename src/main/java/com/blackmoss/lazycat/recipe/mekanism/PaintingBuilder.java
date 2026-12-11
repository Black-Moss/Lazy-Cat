package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ItemStackChemicalToItemStackRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;

import java.util.Objects;

@SuppressWarnings("unused")
public final class PaintingBuilder extends AbstractMekanismRecipeBuilder<PaintingBuilder> {
    private Object mainItem;
    private Object chemical;
    private int chemicalAmount = 1;
    private boolean perTick;

    public PaintingBuilder(RecipeContext context, Object result) {
        super(context, Objects.requireNonNull(result, "result"));
    }

    @Override
    protected PaintingBuilder self() {
        return this;
    }

    @Override
    protected String defaultFolder() {
        return "painting";
    }

    public PaintingBuilder mainItem(Object source) {
        this.mainItem = Objects.requireNonNull(source, "mainItem");
        return this;
    }

    public PaintingBuilder chemical(Object source) {
        return chemical(source, chemicalAmount);
    }

    public PaintingBuilder chemical(Object source, int amount) {
        this.chemical = Objects.requireNonNull(source, "chemical");
        this.chemicalAmount = amount;
        return this;
    }

    public PaintingBuilder perTick(boolean value) {
        this.perTick = value;
        return this;
    }

    @Override
    protected void validate() {
        if (mainItem == null) {
            throw new IllegalStateException("requires a main item input");
        }
        if (chemical == null) {
            throw new IllegalStateException("requires a chemical input");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceKey<Recipe<?>> key) {
        ItemStackChemicalToItemStackRecipeBuilder.painting(
                        itemIngredient(mainItem), chemicalIngredient(chemical, chemicalAmount), result(), perTick)
                .save(output, key.identifier());
    }
}
