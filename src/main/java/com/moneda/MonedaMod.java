package com.moneda;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class MonedaMod implements ModInitializer {
    private static final ResourceKey<Item> KEY = ResourceKey.create(
            Registries.ITEM, Identifier.fromNamespaceAndPath("moneda", "moneda"));
    public static final Item MONEDA = new Item(new Item.Properties().setId(KEY));

    @Override
    public void onInitialize() {
        Registry.register(BuiltInRegistries.ITEM, KEY, MONEDA);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(salida -> salida.accept(MONEDA));
    }
}
