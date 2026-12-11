package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.datagen.recipe.builder.PressurizedReactionRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.Objects;

@SuppressWarnings("unused")
public final class ReactionBuilder extends AbstractMekanismRecipeBuilder<ReactionBuilder> {
    private Object input;
    private Object fluidInput;
    private int fluidInputAmount = 1;
    private Object chemicalInput;
    private int chemicalInputAmount = 1;
    private int duration = 10;
    private Object outputChem;
    private int outputChemAmount = 1;

    public ReactionBuilder(RecipeContext context, Object result) {
        super(context, Objects.requireNonNull(result, "result"));
    }

    @Override
    protected ReactionBuilder self() {
        return this;
    }

    @Override
    protected String defaultFolder() {
        return "reaction";
    }

    public ReactionBuilder input(Object source) {
        this.input = Objects.requireNonNull(source, "input");
        return this;
    }

    public ReactionBuilder fluidInput(Object source) {
        return fluidInput(source, fluidInputAmount);
    }

    public ReactionBuilder fluidInput(Object source, int amount) {
        this.fluidInput = Objects.requireNonNull(source, "fluidInput");
        this.fluidInputAmount = amount;
        return this;
    }

    public ReactionBuilder chemicalInput(Object source) {
        return chemicalInput(source, chemicalInputAmount);
    }

    public ReactionBuilder chemicalInput(Object source, int amount) {
        this.chemicalInput = Objects.requireNonNull(source, "chemicalInput");
        this.chemicalInputAmount = amount;
        return this;
    }

    public ReactionBuilder duration(int duration) {
        this.duration = duration;
        return this;
    }

    public ReactionBuilder outputChem(Object source) {
        return outputChem(source, outputChemAmount);
    }

    public ReactionBuilder outputChem(Object source, int amount) {
        this.outputChem = Objects.requireNonNull(source, "outputChem");
        this.outputChemAmount = amount;
        return this;
    }

    @Override
    protected void validate() {
        if (input == null) {
            throw new IllegalStateException("requires an item input");
        }
        if (fluidInput == null) {
            throw new IllegalStateException("requires a fluid input");
        }
        if (chemicalInput == null) {
            throw new IllegalStateException("requires a chemical input");
        }
        if (duration <= 0) {
            throw new IllegalArgumentException("duration must be positive");
        }
        if (fluidInputAmount < 1) {
            throw new IllegalArgumentException("fluid input amount must be positive");
        }
        if (chemicalInputAmount < 1) {
            throw new IllegalArgumentException("chemical input amount must be positive");
        }
        if (outputChemAmount < 1) {
            throw new IllegalArgumentException("chemical output amount must be positive");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceLocation id) {
        PressurizedReactionRecipeBuilder builder = outputChem == null
                ? PressurizedReactionRecipeBuilder.reaction(
                itemIngredient(input),
                fluidIngredient(fluidInput, fluidInputAmount),
                chemicalIngredient(chemicalInput, chemicalInputAmount),
                duration,
                result())
                : PressurizedReactionRecipeBuilder.reaction(
                itemIngredient(input),
                fluidIngredient(fluidInput, fluidInputAmount),
                chemicalIngredient(chemicalInput, chemicalInputAmount),
                duration,
                result(),
                chemicalStack(outputChem, outputChemAmount));
        builder.build(output, id);
    }
}
