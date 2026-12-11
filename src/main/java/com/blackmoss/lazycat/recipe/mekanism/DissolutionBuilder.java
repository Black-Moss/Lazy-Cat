package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ChemicalDissolutionRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;

import java.util.Objects;

@SuppressWarnings("unused")
public final class DissolutionBuilder extends AbstractMekanismRecipeBuilder<DissolutionBuilder> {
    private Object itemInput;
    private Object chemicalInput;
    private int chemicalInputAmount = 1;
    private Object output;
    private int outputAmount = 1;
    private boolean perTick;

    public DissolutionBuilder(RecipeContext context) {
        super(context, null);
    }

    @Override
    protected DissolutionBuilder self() {
        return this;
    }

    @Override
    protected String defaultIdPath() {
        return sourcePath(output, "output");
    }

    @Override
    protected String defaultFolder() {
        return "processing";
    }

    public DissolutionBuilder itemInput(Object source) {
        this.itemInput = Objects.requireNonNull(source, "itemInput");
        return this;
    }

    public DissolutionBuilder chemicalInput(Object source) {
        return chemicalInput(source, chemicalInputAmount);
    }

    public DissolutionBuilder chemicalInput(Object source, int amount) {
        this.chemicalInput = Objects.requireNonNull(source, "chemicalInput");
        this.chemicalInputAmount = amount;
        return this;
    }

    public DissolutionBuilder output(Object source) {
        return output(source, outputAmount);
    }

    public DissolutionBuilder output(Object source, int amount) {
        this.output = Objects.requireNonNull(source, "output");
        this.outputAmount = amount;
        return this;
    }

    public DissolutionBuilder perTick(boolean value) {
        this.perTick = value;
        return this;
    }

    @Override
    protected void validate() {
        if (itemInput == null) {
            throw new IllegalStateException("requires an item input");
        }
        if (chemicalInput == null) {
            throw new IllegalStateException("requires a chemical input");
        }
        if (output == null) {
            throw new IllegalStateException("requires a chemical output");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceKey<Recipe<?>> key) {
        ChemicalDissolutionRecipeBuilder.dissolution(
                        itemIngredient(itemInput), chemicalIngredient(chemicalInput, chemicalInputAmount),
                        chemicalTemplate(this.output, outputAmount), perTick)
                .save(output, key.identifier());
    }
}
