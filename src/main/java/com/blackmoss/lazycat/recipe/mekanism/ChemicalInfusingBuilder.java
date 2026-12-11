package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ChemicalChemicalToChemicalRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;

import java.util.Objects;

@SuppressWarnings("unused")
public final class ChemicalInfusingBuilder extends AbstractMekanismRecipeBuilder<ChemicalInfusingBuilder> {
    private Object left;
    private Object right;
    private Object output;
    private int outputAmount = 1;

    public ChemicalInfusingBuilder(RecipeContext context) {
        super(context, null);
    }

    @Override
    protected ChemicalInfusingBuilder self() {
        return this;
    }

    @Override
    protected String defaultIdPath() {
        return sourcePath(output, "output");
    }

    @Override
    protected String defaultFolder() {
        return "chemical_infusing";
    }

    public ChemicalInfusingBuilder left(Object source) {
        this.left = Objects.requireNonNull(source, "left");
        return this;
    }

    public ChemicalInfusingBuilder right(Object source) {
        this.right = Objects.requireNonNull(source, "right");
        return this;
    }

    public ChemicalInfusingBuilder output(Object source) {
        return output(source, outputAmount);
    }

    public ChemicalInfusingBuilder output(Object source, int amount) {
        this.output = Objects.requireNonNull(source, "output");
        this.outputAmount = amount;
        return this;
    }

    @Override
    protected void validate() {
        if (left == null) {
            throw new IllegalStateException("requires a left chemical input");
        }
        if (right == null) {
            throw new IllegalStateException("requires a right chemical input");
        }
        if (output == null) {
            throw new IllegalStateException("requires a chemical output");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceKey<Recipe<?>> key) {
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                        chemicalIngredient(left, 1), chemicalIngredient(right, 1),
                        chemicalTemplate(this.output, outputAmount))
                .save(output, key.identifier());
    }
}
