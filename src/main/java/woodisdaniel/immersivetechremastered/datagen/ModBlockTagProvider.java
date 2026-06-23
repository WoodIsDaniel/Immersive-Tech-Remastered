package woodisdaniel.immersivetechremastered.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import woodisdaniel.immersivetechremastered.ImmersiveTechRemastered;
import woodisdaniel.immersivetechremastered.common.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ImmersiveTechRemastered.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(BlockTags.SLABS)
                .add(ModBlocks.REINFORCED_COKE_BRICK_SLAB.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.REINFORCED_COKE_BRICK.get())
                .add(ModBlocks.REINFORCED_COKE_BRICK_SLAB.get());
    }
}