package net.farkas.wildaside.item;

import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.farkas.wildaside.WildAside;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(WildAside.MOD_ID, Registries.CREATIVE_MODE_TAB);

    public static RegistrySupplier<CreativeModeTab> WILDASIDE_TAB;

    public static void init() {
        WILDASIDE_TAB = CREATIVE_MODE_TABS.register("wildaside",
                () -> CreativeTabRegistry.create(Component.translatable("creativetab.wildaside_tab"), () ->  new ItemStack(ModItems.VIBRION.get())));

        CREATIVE_MODE_TABS.register();
    }
}
