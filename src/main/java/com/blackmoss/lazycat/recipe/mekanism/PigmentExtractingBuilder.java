package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ItemStackToChemicalRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;

import java.util.Objects;

@SuppressWarnings("unused")
public final class PigmentExtractingBuilder extends AbstractMekanismRecipeBuilder<PigmentExtractingBuilder> {
    private Object input;
    private Object output;
    private int outputAmount = 1;

    public PigmentExtractingBuilder(RecipeContext context) {
        super(context, null);
    }

    @Override
    protected PigmentExtractingBuilder self() {
        return this;
    }

    @Override
    protected String defaultIdPath() {
        return sourcePath(output, "output");
    }

    @Override
    protected String defaultFolder() {
        return "pigment_extracting";
    }

    public PigmentExtractingBuilder input(Object source) {
        this.input = Objects.requireNonNull(source, "input");
        return this;
    }

    public PigmentExtractingBuilder output(Object source) {
        return output(source, outputAmount);
    }

    public PigmentExtractingBuilder output(Object source, int amount) {
        this.output = Objects.requireNonNull(source, "output");
        this.outputAmount = amount;
        return this;
    }

    @Override
    protected void validate() {
        if (input == null) {
            throw new IllegalStateException("requires an item input");
        }
        if (output == null) {
            throw new IllegalStateException("requires a chemical output");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceKey<Recipe<?>> key) {
        ItemStackToChemicalRecipeBuilder.pigmentExtracting(
                        itemIngredient(input), chemicalTemplate(this.output, outputAmount))
                .save(output, key.identifier());
    }
}
