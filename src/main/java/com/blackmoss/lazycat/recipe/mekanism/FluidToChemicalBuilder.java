package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.datagen.recipe.builder.RotaryRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;

import java.util.Objects;

@SuppressWarnings("unused")
public final class FluidToChemicalBuilder extends AbstractMekanismRecipeBuilder<FluidToChemicalBuilder> {
    private Object fluidInput;
    private int fluidInputAmount = 1;
    private Object chemicalOutput;
    private int chemicalOutputAmount = 1;

    public FluidToChemicalBuilder(RecipeContext context) {
        super(context, null);
    }

    @Override
    protected FluidToChemicalBuilder self() {
        return this;
    }

    @Override
    protected String defaultIdPath() {
        return sourcePath(chemicalOutput, "chemicalOutput");
    }

    @Override
    protected String defaultFolder() {
        return "rotary";
    }

    public FluidToChemicalBuilder fluidInput(Object source) {
        return fluidInput(source, fluidInputAmount);
    }

    public FluidToChemicalBuilder fluidInput(Object source, int amount) {
        this.fluidInput = Objects.requireNonNull(source, "fluidInput");
        this.fluidInputAmount = amount;
        return this;
    }

    public FluidToChemicalBuilder chemicalOutput(Object source) {
        return chemicalOutput(source, chemicalOutputAmount);
    }

    public FluidToChemicalBuilder chemicalOutput(Object source, int amount) {
        this.chemicalOutput = Objects.requireNonNull(source, "chemicalOutput");
        this.chemicalOutputAmount = amount;
        return this;
    }

    @Override
    protected void validate() {
        if (fluidInput == null) {
            throw new IllegalStateException("requires a fluid input");
        }
        if (chemicalOutput == null) {
            throw new IllegalStateException("requires a chemical output");
        }
        if (fluidInputAmount < 1) {
            throw new IllegalArgumentException("fluid input amount must be positive");
        }
        if (chemicalOutputAmount < 1) {
            throw new IllegalArgumentException("chemical output amount must be positive");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceKey<Recipe<?>> key) {
        RotaryRecipeBuilder.rotary(
                        fluidIngredient(fluidInput, fluidInputAmount),
                        chemicalTemplate(chemicalOutput, chemicalOutputAmount))
                .save(output, key.identifier());
    }
}
