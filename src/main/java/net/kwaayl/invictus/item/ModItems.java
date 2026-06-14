package net.kwaayl.invictus.item;

import net.kwaayl.invictus.Invictus;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    //Register to a deferred list passed to minecraft when needed
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Invictus.MOD_ID);

    //Items
    public static final RegistryObject<Item> RAW_UMBRITE =  ITEMS.register("raw_umbrite",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> FLAWED_UMBRITE =  ITEMS.register("flawed_umbrite",
            () -> new Item(new Item.Properties()));


    //Register to an event bus design pattern that handles encapsulated "bus" events
    public static void register(IEventBus eventBus){
         ITEMS.register(eventBus);
    }
}
