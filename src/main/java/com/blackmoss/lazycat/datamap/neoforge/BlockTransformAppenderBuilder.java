package com.blackmoss.lazycat.datamap.neoforge;

import com.blackmoss.lazycat.api.datamap.AbstractDataMapBuilder;
import com.blackmoss.lazycat.api.datamap.DataMapContext;
import com.blackmoss.lazycat.api.datamap.DataMapTargets;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.BlockTransformAppender;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;

@SuppressWarnings("unused")
public final class BlockTransformAppenderBuilder extends AbstractDataMapBuilder<BlockTransformer, BlockTransformAppender> {
    private final List<BlockTransformer.BlockTransformData> entries = new ArrayList<>();

    public BlockTransformAppenderBuilder(DataMapContext context, ResourceKey<BlockTransformer> transformer) {
        this(context, DataMapTargets.entry(Objects.requireNonNull(transformer, "transformer")));
    }

    public BlockTransformAppenderBuilder(DataMapContext context, Identifier id) {
        this(context, DataMapTargets.entry(Objects.requireNonNull(id, "id")));
    }

    public BlockTransformAppenderBuilder(DataMapContext context, TagKey<BlockTransformer> tag) {
        this(context, DataMapTargets.tag(Objects.requireNonNull(tag, "tag")));
    }

    private BlockTransformAppenderBuilder(
            DataMapContext context,
            BiConsumer<DataMapProvider.Builder<BlockTransformAppender, BlockTransformer>, BlockTransformAppender> target) {
        super(context, NeoForgeDataMaps.BLOCK_TRANSFORM_APPENDERS, target);
    }

    public BlockTransformAppenderBuilder entry(BlockTransformer.BlockTransformData entry) {
        this.entries.add(Objects.requireNonNull(entry, "entry"));
        return this;
    }

    public BlockTransformAppenderBuilder entries(BlockTransformer.BlockTransformData... entries) {
        Objects.requireNonNull(entries, "entries");
        for (BlockTransformer.BlockTransformData entry : entries) {
            this.entry(entry);
        }
        return this;
    }

    @Override
    protected BlockTransformAppender build() {
        if (this.entries.isEmpty()) {
            throw new IllegalStateException("block transform appender needs at least one entry");
        }
        return new BlockTransformAppender(List.copyOf(this.entries));
    }
}
