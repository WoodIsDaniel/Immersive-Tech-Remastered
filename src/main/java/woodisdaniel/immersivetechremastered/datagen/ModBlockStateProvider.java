package woodisdaniel.immersivetechremastered.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import woodisdaniel.immersivetechremastered.ImmersiveTechRemastered;
import woodisdaniel.immersivetechremastered.common.block.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ImmersiveTechRemastered.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.REINFORCED_COKE_BRICK);

        slabBlock(ModBlocks.REINFORCED_COKE_BRICK_SLAB.get(), blockTexture(ModBlocks.REINFORCED_COKE_BRICK.get()), blockTexture(ModBlocks.REINFORCED_COKE_BRICK.get()));
        blockItem(ModBlocks.REINFORCED_COKE_BRICK_SLAB);

    }


    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("immersivetechremastered:block/" + deferredBlock.getId().getPath()));
    }
}