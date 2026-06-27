package woodisdaniel.immersivetechremastered.common.blockentity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import woodisdaniel.immersivetechremastered.ImmersiveTechRemastered;
import woodisdaniel.immersivetechremastered.common.block.ModBlocks;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, ImmersiveTechRemastered.MOD_ID);

    public static final Supplier<BlockEntityType<AdvancedCokeOvenBlockEntity>> ADVANCED_COKE_OVEN_BE =
            BLOCK_ENTITIES.register("advanced_coke_oven_be", () -> BlockEntityType.Builder.of(
                    AdvancedCokeOvenBlockEntity::new, ModBlocks.ADVANCED_COKE_OVEN.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}