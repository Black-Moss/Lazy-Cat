package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ChemicalToChemicalRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;

import java.util.Objects;

@SuppressWarnings("unused")
public final class CentrifugingBuilder extends AbstractMekanismRecipeBuilder<CentrifugingBuilder> {
    private Object input;
    private Object output;
    private int outputAmount = 1;

    public CentrifugingBuilder(RecipeContext context) {
        super(context, null);
    }

    @Override
    protected CentrifugingBuilder self() {
        return this;
    }

    @Override
    protected String defaultIdPath() {
        return sourcePath(output, "output");
    }

    @Override
    protected String defaultFolder() {
        return "centrifuging";
    }

    public CentrifugingBuilder input(Object source) {
        this.input = Objects.requireNonNull(source, "input");
        return this;
    }

    public CentrifugingBuilder output(Object source) {
        return output(source, outputAmount);
    }

    public CentrifugingBuilder output(Object source, int amount) {
        this.output = Objects.requireNonNull(source, "output");
        this.outputAmount = amount;
        return this;
    }

    @Override
    protected void validate() {
        if (input == null) {
            throw new IllegalStateException("requires a chemical input");
        }
        if (output == null) {
            throw new IllegalStateException("requires a chemical output");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceKey<Recipe<?>> key) {
        ChemicalToChemicalRecipeBuilder.centrifuging(
                        chemicalIngredient(input, 1), chemicalTemplate(this.output, outputAmount))
                .save(output, key.identifier());
    }
}
