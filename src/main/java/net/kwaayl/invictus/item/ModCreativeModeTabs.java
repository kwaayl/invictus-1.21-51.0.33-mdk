package net.kwaayl.invictus.item;

import net.kwaayl.invictus.Invictus;
import net.kwaayl.invictus.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Invictus.MOD_ID);

    public static final RegistryObject<CreativeModeTab> UMBRITE_ITEMS_TAB = CREATIVE_MODE_TABS.register("umbrite_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.FLAWED_UMBRITE.get()))
                    .title(Component.translatable("creativetab.invictus.umbrite_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.RAW_UMBRITE.get());
                        output.accept(ModItems.FLAWED_UMBRITE.get());
                    }).build());

    public static final RegistryObject<CreativeModeTab> UMBRITE_BLOCKS_TAB = CREATIVE_MODE_TABS.register("umbrite_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.FLAWED_UMBRITE_BLOCK.get()))
                    .withTabsBefore(UMBRITE_ITEMS_TAB.getId())
                    .title(Component.translatable("creativetab.invictus.umbrite_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.RAW_UMBRITE_BLOCK.get());
                        output.accept(ModBlocks.FLAWED_UMBRITE_BLOCK.get());
                    }).build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
