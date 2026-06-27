package woodisdaniel.immersivetechremastered;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import woodisdaniel.immersivetechremastered.common.blockentity.ModBlockEntities;
import woodisdaniel.immersivetechremastered.gui.menu.ModMenus;
import woodisdaniel.immersivetechremastered.gui.screen.AdvancedCokeOvenScreen;
import woodisdaniel.immersivetechremastered.common.ModCreativeModeTabs;
import woodisdaniel.immersivetechremastered.common.block.ModBlocks;
import woodisdaniel.immersivetechremastered.common.item.ModItems;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ImmersiveTechRemastered.MOD_ID)
public class ImmersiveTechRemastered {
    public static final String MOD_ID = "immersivetechremastered";
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public ImmersiveTechRemastered(IEventBus modEventBus, ModContainer modContainer) {
        // Core Setup
        modEventBus.addListener(this::commonSetup);

        // Game Events
        NeoForge.EVENT_BUS.register(this);

        // Config
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        // Creative Tabs
        ModCreativeModeTabs.register(modEventBus);

        // Register Items, Blocks, Fluids, BlockEntities, Multiblocks, Menus, Recipes.
        ModItems.register(modEventBus);

        ModBlocks.register(modEventBus);

        ModMenus.register(modEventBus);

        ModBlockEntities.register(modEventBus);

        //ModMultiblockLogics.init(modEventBus);

        //ModRecipeTypes.init(modEventBus);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        static void onClientSetup(FMLClientSetupEvent event) {

        }

        // Register Screens
        @SubscribeEvent
        public static void registerScreens(RegisterMenuScreensEvent event) {
            event.register(ModMenus.ADVANCED_COKE_OVEN_MENU.get(), AdvancedCokeOvenScreen::new);
            //event.register(ModMenuTypes.DISTILLER_MENU.getType(), DistillerScreen::new);
        }
    }
}