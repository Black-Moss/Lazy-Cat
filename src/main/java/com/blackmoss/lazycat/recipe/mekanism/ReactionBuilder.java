package com.blackmoss.lazycat.recipe.mekanism;

import com.blackmoss.lazycat.api.recipe.RecipeContext;
import com.blackmoss.lazycat.api.recipe.mekanism.AbstractMekanismRecipeBuilder;
import mekanism.api.MekanismAPI;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.datagen.recipe.builder.PressurizedReactionRecipeBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;

import java.util.Objects;

@SuppressWarnings("unused")
public final class ReactionBuilder extends AbstractMekanismRecipeBuilder<ReactionBuilder> {
    private Object solid;
    private Object fluid;
    private int fluidAmount = 1;
    private Object chemical;
    private int chemicalAmount = 1;
    private int duration = 100;
    private Object chemicalOutput;
    private int chemicalOutputAmount = 1;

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

    public ReactionBuilder solid(Object source) {
        this.solid = Objects.requireNonNull(source, "solid");
        return this;
    }

    public ReactionBuilder fluid(Object source) {
        return fluid(source, fluidAmount);
    }

    public ReactionBuilder fluid(Object source, int amount) {
        this.fluid = Objects.requireNonNull(source, "fluid");
        this.fluidAmount = amount;
        return this;
    }

    public ReactionBuilder chemical(Object source) {
        return chemical(source, chemicalAmount);
    }

    public ReactionBuilder chemical(Object source, int amount) {
        this.chemical = Objects.requireNonNull(source, "chemical");
        this.chemicalAmount = amount;
        return this;
    }

    public ReactionBuilder duration(int ticks) {
        this.duration = ticks;
        return this;
    }

    public ReactionBuilder chemicalOutput(Object source) {
        return chemicalOutput(source, chemicalOutputAmount);
    }

    public ReactionBuilder chemicalOutput(Object source, int amount) {
        this.chemicalOutput = Objects.requireNonNull(source, "chemicalOutput");
        this.chemicalOutputAmount = amount;
        return this;
    }

    @SuppressWarnings("unchecked")
    private Holder<Chemical> chemicalHolder(Object source) {
        HolderGetter<Chemical> chemicals = context().registries().lookupOrThrow(MekanismAPI.CHEMICAL_REGISTRY_NAME);
        if (source instanceof Holder<?> holder) {
            return (Holder<Chemical>) holder;
        }
        if (source instanceof ResourceKey<?> key) {
            return chemicals.getOrThrow((ResourceKey<Chemical>) key);
        }
        if (source instanceof String text) {
            return chemicals.getOrThrow(ResourceKey.create(MekanismAPI.CHEMICAL_REGISTRY_NAME, Identifier.parse(text)));
        }
        throw new IllegalArgumentException("Unsupported Mekanism chemical source: " + source.getClass().getName());
    }

    @Override
    protected void validate() {
        if (solid == null) {
            throw new IllegalStateException("requires a solid input");
        }
        if (fluid == null) {
            throw new IllegalStateException("requires a fluid input");
        }
        if (chemical == null) {
            throw new IllegalStateException("requires a chemical input");
        }
        if (chemicalOutput == null) {
            throw new IllegalStateException("requires a chemical output");
        }
        if (duration < 1) {
            throw new IllegalArgumentException("duration must be positive");
        }
        if (fluidAmount < 1) {
            throw new IllegalArgumentException("fluid input amount must be positive");
        }
        if (chemicalAmount < 1) {
            throw new IllegalArgumentException("chemical input amount must be positive");
        }
        if (chemicalOutputAmount < 1) {
            throw new IllegalArgumentException("chemical output amount must be positive");
        }
    }

    @Override
    protected void build(RecipeOutput output, ResourceKey<Recipe<?>> key) {
        ChemicalStackTemplate outputChem = new ChemicalStackTemplate(chemicalHolder(chemicalOutput), chemicalOutputAmount);
        PressurizedReactionRecipeBuilder.reaction(
                        itemIngredient(solid), fluidIngredient(fluid, fluidAmount), chemicalIngredient(chemical, chemicalAmount),
                        duration, result(), outputChem)
                .save(output, key.identifier());
    }
}
