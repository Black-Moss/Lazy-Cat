package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.datagen.recipe.builder.FluidToFluidRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.Objects;

@SuppressWarnings("unused")
public final class EvaporatingBuilder extends AbstractMekanismRecipeBuilder<EvaporatingBuilder> {
    private Object input;
    private int inputAmount = 1;
    private Object output;
    private int outputAmount = 1;

    public EvaporatingBuilder(RecipeContext context) {
        super(context, null);
    }

    @Override
    protected EvaporatingBuilder self() {
        return this;
    }

    @Override
    protected String defaultFolder() {
        return "evaporating";
    }

    @Override
    protected String defaultIdPath() {
        return sourcePath(this.output, "output");
    }

    public EvaporatingBuilder input(Object source) {
        return input(source, inputAmount);
    }

    public EvaporatingBuilder input(Object source, int amount) {
        this.input = Objects.requireNonNull(source, "input");
        this.inputAmount = amount;
        return this;
    }

    public EvaporatingBuilder output(Object source) {
        return output(source, outputAmount);
    }

    public EvaporatingBuilder output(Object source, int amount) {
        this.output = Objects.requireNonNull(source, "output");
        this.outputAmount = amount;
        return this;
    }

    @Override
    protected void validate() {
        if (input == null) {
            throw new IllegalStateException("requires a fluid input");
        }
        if (output == null) {
            throw new IllegalStateException("requires a fluid output");
        }
        if (inputAmount < 1) {
            throw new IllegalArgumentException("fluid input amount must be positive");
        }
        if (outputAmount < 1) {
            throw new IllegalArgumentException("fluid output amount must be positive");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceLocation id) {
        FluidToFluidRecipeBuilder.evaporating(
                fluidIngredient(input, inputAmount), fluidStack(this.output, outputAmount)).build(output, id);
    }
}
