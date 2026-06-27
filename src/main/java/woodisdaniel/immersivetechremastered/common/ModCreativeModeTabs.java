package woodisdaniel.immersivetechremastered.common;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import woodisdaniel.immersivetechremastered.ImmersiveTechRemastered;
import woodisdaniel.immersivetechremastered.common.block.ModBlocks;
import woodisdaniel.immersivetechremastered.common.item.ModItems;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ImmersiveTechRemastered.MOD_ID);

    public static final Supplier<CreativeModeTab> IMMERSIVETECH_TAB = CREATIVE_MODE_TAB.register("immersivetech_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SALT.get()))
                    .title(Component.translatable("creativetab.immersivetechremastered.immersivetech_tab"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModBlocks.REINFORCED_COKE_BRICK);
                        output.accept(ModBlocks.REINFORCED_COKE_BRICK_SLAB);
                        output.accept(ModItems.SALT);

                        output.accept(ModBlocks.ADVANCED_COKE_OVEN);

                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}