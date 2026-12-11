package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.datagen.recipe.builder.RotaryRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;

import java.util.Objects;

@SuppressWarnings("unused")
public final class ChemicalToFluidBuilder extends AbstractMekanismRecipeBuilder<ChemicalToFluidBuilder> {
    private Object chemicalInput;
    private int chemicalInputAmount = 1;
    private Object fluidOutput;
    private int fluidOutputAmount = 1;

    public ChemicalToFluidBuilder(RecipeContext context) {
        super(context, null);
    }

    @Override
    protected ChemicalToFluidBuilder self() {
        return this;
    }

    @Override
    protected String defaultIdPath() {
        return sourcePath(fluidOutput, "fluidOutput");
    }

    @Override
    protected String defaultFolder() {
        return "rotary";
    }

    public ChemicalToFluidBuilder chemicalInput(Object source) {
        return chemicalInput(source, chemicalInputAmount);
    }

    public ChemicalToFluidBuilder chemicalInput(Object source, int amount) {
        this.chemicalInput = Objects.requireNonNull(source, "chemicalInput");
        this.chemicalInputAmount = amount;
        return this;
    }

    public ChemicalToFluidBuilder fluidOutput(Object source) {
        return fluidOutput(source, fluidOutputAmount);
    }

    public ChemicalToFluidBuilder fluidOutput(Object source, int amount) {
        this.fluidOutput = Objects.requireNonNull(source, "fluidOutput");
        this.fluidOutputAmount = amount;
        return this;
    }

    @Override
    protected void validate() {
        if (chemicalInput == null) {
            throw new IllegalStateException("requires a chemical input");
        }
        if (fluidOutput == null) {
            throw new IllegalStateException("requires a fluid output");
        }
        if (chemicalInputAmount < 1) {
            throw new IllegalArgumentException("chemical input amount must be positive");
        }
        if (fluidOutputAmount < 1) {
            throw new IllegalArgumentException("fluid output amount must be positive");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceKey<Recipe<?>> key) {
        RotaryRecipeBuilder.rotary(
                        chemicalIngredient(chemicalInput, chemicalInputAmount),
                        fluidTemplate(fluidOutput, fluidOutputAmount))
                .save(output, key.identifier());
    }
}
