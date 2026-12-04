package net.qubikstudios.sneakytreegrowing.config;

import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.config.Configuration;

import java.io.File;

/**
 * 1.7.10 port of the upstream {@code MainConfig} (ForgeConfigSpec based).
 * <p>
 * Upstream stores this as {@code config/Qubik Studios Mods/SneakyTreeGrowing/main.toml};
 * the 1.7.10 {@link Configuration} API can only write the legacy {@code .cfg} format,
 * so the file is {@code config/Qubik Studios Mods/SneakyTreeGrowing/main.cfg}.
 * <p>
 * Values are cached in static fields so the per-tick hot path never touches the
 * configuration object. {@link #load(File)} is called again on config reload.
 */
public final class MainConfig {

    private static final int DEFAULT_TREE_MEAL_RADIUS = 6;
    private static final int DEFAULT_TREE_MEAL_CHANCE = 15;
    private static final boolean DEFAULT_USE_INVENTORY_BONE_MEAL = false;
    private static final boolean DEFAULT_REMOVE_HUNGER = true;

    private static final String CATEGORY = "SneakyTreeGrowing";

    private static int treeMealRadius = DEFAULT_TREE_MEAL_RADIUS;
    private static int treeMealChance = DEFAULT_TREE_MEAL_CHANCE;
    private static boolean useInventoryBoneMeal = DEFAULT_USE_INVENTORY_BONE_MEAL;
    private static boolean removeHunger = DEFAULT_REMOVE_HUNGER;

    private static Configuration configuration;

    private MainConfig() {
    }

    public static void init(FMLPreInitializationEvent event) {
        File dir = new File(event.getModConfigurationDirectory(), "Qubik Studios Mods/SneakyTreeGrowing");
        configuration = new Configuration(new File(dir, "main.cfg"));
        configuration.load();
        read();
        if (configuration.hasChanged()) {
            configuration.save();
        }
    }

    public static void reload() {
        if (configuration == null) {
            return;
        }
        configuration.load();
        read();
    }

    private static void read() {
        treeMealRadius = configuration.getInt(
                "Tree-Meal-Radius",
                CATEGORY,
                DEFAULT_TREE_MEAL_RADIUS,
                1,
                1000,
                "Increasing this value will change the area-of-effect from the mod\nDefault value: "
                        + DEFAULT_TREE_MEAL_RADIUS
        );
        treeMealChance = configuration.getInt(
                "Tree-Meal-Chance",
                CATEGORY,
                DEFAULT_TREE_MEAL_CHANCE,
                1,
                100,
                "Changing this value will change the chance if a Bone Meal effect gets applied or not\nDefault value: "
                        + DEFAULT_TREE_MEAL_CHANCE
        );
        useInventoryBoneMeal = configuration.getBoolean(
                "Use-Inventory-Bone-Meal",
                CATEGORY,
                DEFAULT_USE_INVENTORY_BONE_MEAL,
                "Removes one Bone Meal from player inventory when Bone Meal gets applied over Sneaky Tree Growing\nDefault value: "
                        + DEFAULT_USE_INVENTORY_BONE_MEAL
        );
        removeHunger = configuration.getBoolean(
                "Remove-Hunger",
                CATEGORY,
                DEFAULT_REMOVE_HUNGER,
                "Removes more Hunger when sneaking and effect gets applied\nDefault value: "
                        + DEFAULT_REMOVE_HUNGER
        );
    }

    public static Configuration getConfiguration() {
        return configuration;
    }

    public static int getTreeMealRadius() {
        return treeMealRadius;
    }

    public static int getTreeMealChance() {
        return treeMealChance;
    }

    public static boolean isUseInventoryBoneMeal() {
        return useInventoryBoneMeal;
    }

    public static boolean isRemoveHunger() {
        return removeHunger;
    }
}
