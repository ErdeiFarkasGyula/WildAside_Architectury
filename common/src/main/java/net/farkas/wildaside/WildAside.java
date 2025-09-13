package net.farkas.wildaside;

import net.farkas.wildaside.item.ModCreativeModeTabs;
import net.farkas.wildaside.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class WildAside {
    public static final String MOD_ID = "wildaside";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        LOGGER.info("Initializing Wild Aside");

        ModCreativeModeTabs.CREATIVE_MODE_TABS.register();
        ModItems.ITEMS.register();

        ModCreativeModeTabs.init();
        ModItems.init();
    }
}
