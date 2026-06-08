package com.nsu_duxs.crazywarden;

import net.neoforged.neoforge.common.ModConfigSpec;

public class configurationFile {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.ConfigValue<String> DIMENSION;
    public static final ModConfigSpec.IntValue DROPS_MAX;
    public static final ModConfigSpec.IntValue DROPS_MIN;
    public static final ModConfigSpec.BooleanValue DISABLE_WARDEN_TRUE_DROP;

    static{
        BUILDER.push("Crazy Warden Mod Configuration");
        DIMENSION = BUILDER.comment("Dimension Id where the mod will work").define("dimension","minecraft:overworld");
        DROPS_MAX = BUILDER.comment("maximum number of itens Warden will drop.").defineInRange("dropsMin", 10, 1, 128);
        DROPS_MIN = BUILDER.comment("minimun number of itens Warden will drop. Minimun 1").defineInRange("dropsMin", 3, 1, 64);
        DISABLE_WARDEN_TRUE_DROP = BUILDER.comment("Disable original Warden drop").define("disable_warden_original_drop", true);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
