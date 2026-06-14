package net.kwaayl.invictus.block;

import net.kwaayl.invictus.Invictus;
import net.kwaayl.invictus.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Invictus.MOD_ID);

    //Blocks Registered

    public static final RegistryObject<Block> FLAWED_UMBRITE_BLOCK = registerBlock("flawed_umbrite_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(9f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
    public static final RegistryObject<Block> RAW_UMBRITE_BLOCK = registerBlock("raw_umbrite_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(9f).requiresCorrectToolForDrops().sound(SoundType.TUFF)));

    //System to register the items
    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block){
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
