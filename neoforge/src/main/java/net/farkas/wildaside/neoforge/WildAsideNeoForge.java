package net.farkas.wildaside.neoforge;

import net.farkas.wildaside.WildAside;
import net.neoforged.fml.common.Mod;

@Mod(WildAside.MOD_ID)
public final class WildAsideNeoForge {
    public WildAsideNeoForge() {
        // Run our common setup.
        WildAside.init();
    }
}
