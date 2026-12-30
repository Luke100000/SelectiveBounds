package net.conczin.selectivebounds.config;

import net.conczin.selectivebounds.Common;
import net.conczin.selectivebounds.TagManager;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

public final class Config extends JsonConfig {
    private static final Config INSTANCE = loadConfig();

    public Config() {
        super(Common.MOD_ID);
    }

    public static Config getInstance() {
        return INSTANCE;
    }

    private static Config loadConfig() {
        Config config = loadOrCreate(new Config(), Config.class);
        config.validateOverrides();
        return config;
    }

    private void validateOverrides() {
        if (overrides == null) {
            LOGGER.warn("Ignoring null outline override list.");
            overrides = new ArrayList<>();
            return;
        }

        for (int i = overrides.size() - 1; i >= 0; i--) {
            OutlineOverride override = overrides.get(i);
            if (override == null || isInvalidSelector(override.item) || isInvalidSelector(override.block)) {
                LOGGER.warn("Ignoring invalid outline override at index {}: item and block must be resource IDs, tags, or 'all'.", i);
                overrides.remove(i);
            }
        }
    }

    private static boolean isInvalidSelector(String selector) {
        if (selector == null) return true;
        ResourceLocation location = ResourceLocation.tryParse(selector.startsWith("#") ? selector.substring(1) : selector);
        return location == null || location.getPath().isEmpty();
    }

    @Override
    int getVersion() {
        return 0;
    }

    public static class OutlineOverride {
        public OutlineOverride(String item, String block, boolean show, boolean hard) {
            this.item = item;
            this.block = block;
            this.show = show;
            this.hard = hard;
        }

        public String item;
        public String block;
        public boolean show;
        public boolean hard;
    }

    @SuppressWarnings("unused")
    public String _documentation = "https://github.com/Luke100000/SelectiveBounds/blob/1.21.1/common/src/main/java/net/conczin/selectivebounds/config/Config.java";

    // Show bounds when sneaking
    public boolean showOnSneak = true;

    // Show bounds when interacting with a block (placement, breaking, etc.)
    public boolean showOnAction = true;
    public float showOnActionTime = 2.0f;

    // Hide bounds when attack is blocked (e.g., sword in creative mode)
    public boolean considerCanAttackBlock = true;

    // Hide bounds when the tool is not the correct tool for drops
    public boolean considerIsCorrectToolForDrops = true;

    // Shows bounds when a block can be placed (Experimental)
    public boolean considerCanBePlaced = false;

    // Overrides of item-on-block interactions
    // Supports item/block resource locations, tags, and "all".
    public List<OutlineOverride> overrides = new ArrayList<>();

    {
        overrides.add(new OutlineOverride("minecraft:stick", "#minecraft:candles", true, false));
        overrides.add(new OutlineOverride("all", "minecraft:nether_portal", false, true));
    }

    transient public TagManager tagManager = new TagManager(this);
}
