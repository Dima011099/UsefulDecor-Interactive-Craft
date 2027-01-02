package com.dweb.useful_interactive.registry;

import com.dweb.useful_interactive.registry.blocks.ModArchitecturalBlocks;
import com.dweb.useful_interactive.registry.blocks.ModStorageBlocks;
import com.dweb.useful_interactive.registry.blocks.ModUtilityBlocks;
import com.dweb.useful_interactive.registry.items.KeyItem;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;



public class ModItemGroups {
    // Создаем ключ для группы ItemGroup
    @SuppressWarnings("null")
    public static final CreativeModeTab USEFUL_GROUP = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath("useful_interactive", "useful_group"), 
            CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)// FabricItemGroup.builder()
                    // Иконка вкладки (например, ваша коробка)
                    .icon(() -> new ItemStack(ModStorageBlocks.BOX_BLOCK)) 
                    // Название вкладки (используйте перевод в lang файле)//displayName
                    .title(Component.translatable("itemGroup.useful_interactive.useful_group"))
                    // Добавляем предметы в группу
                    .displayItems((displayContext, entries) -> {
                        entries.accept(KeyItem.MY_ITEM);

                        /* Storage *** Chest */
                        entries.accept(ModStorageBlocks.BOX_BLOCK);
                        entries.accept(ModStorageBlocks.OAK_BOX_BLOCK);
                        entries.accept(ModStorageBlocks.BIRCH_BOX_BLOCK);
                        entries.accept(ModStorageBlocks.VAMPIRE_CHEST_BLOCK);
                        entries.accept(ModStorageBlocks.DARK_CHEST_BLOCK);
                        entries.accept(ModStorageBlocks.SPIDER_CHEST_BLOCK);
                        /* Storage *** Cabinet */
                        entries.accept(ModStorageBlocks.BIRCH_BOX_CABINET_BLOCK);
                        entries.accept(ModStorageBlocks.BROWN_CABINET_BLOCK);
                        entries.accept(ModStorageBlocks.DESERT_CABINET_BLOCK);
                        entries.accept(ModStorageBlocks.GLASS_CABINET_BLOCK);
                        entries.accept(ModStorageBlocks.NIGHT_CABINET_BLOCK);
                        entries.accept(ModStorageBlocks.SPIDER_CABINET_BLOCK);
                        entries.accept(ModStorageBlocks.VAMPIERE_CABINET_BLOCK);

                        /* Windows */
                        entries.accept(ModArchitecturalBlocks.OAK_GLASS_PANE);
                        entries.accept(ModArchitecturalBlocks.OAK_IRON_GLASS_PANE);
                        entries.accept(ModArchitecturalBlocks.IRON_GLASS_PANE);
                        entries.accept(ModArchitecturalBlocks.BIRCH_IRON_GLASS_PANE);
                        entries.accept(ModArchitecturalBlocks.VAMPIRE_WINDOW);
                        entries.accept(ModArchitecturalBlocks.DARK_WINDOW);
                        entries.accept(ModArchitecturalBlocks.SPIDER_WINDOW_1);
                        entries.accept(ModArchitecturalBlocks.SPIDER_WINDOW_2);

                        entries.accept(ModArchitecturalBlocks.DESERT_BAMBOO_GRATE_BLOCK);
                        entries.accept(ModArchitecturalBlocks.DESERT_COLORS_WINDOW_BLOCK);
                        entries.accept(ModArchitecturalBlocks.DESERT_FRAMED_WINDOW_BLOCK);
                        entries.accept(ModArchitecturalBlocks.DESERT_SHUTTERS_BLOCK);
                        entries.accept(ModArchitecturalBlocks.DESERT_TERRACOTTA_GRATE_BLOCK);
                        entries.accept(ModArchitecturalBlocks.DESERT_WOOD_LOUVER_BLOCK);
                        entries.accept(ModArchitecturalBlocks.DESERT_SANDSTONE_GRATE_BLOCK);

                        /* Garden */
                        entries.accept(ModArchitecturalBlocks.BIRCH_GARDEN_TRELLIS_BLOCK);
                        entries.accept(ModArchitecturalBlocks.BIRCH_DECORATIVE_STRIP_1_BLOCK);
                        entries.accept(ModArchitecturalBlocks.BIRCH_DECORATIVE_STRIP_2_BLOCK);

                        /* Doors */
                        entries.accept(ModArchitecturalBlocks.BIRCH_DECOR_DOOR);
                        entries.accept(ModArchitecturalBlocks.GLASS_DECOR_DOOR);
                        entries.accept(ModArchitecturalBlocks.OAK_GLASS_DECOR_DOOR);
                        entries.accept(ModArchitecturalBlocks.METAL_DECOR_DOOR);
                        entries.accept(ModArchitecturalBlocks.OAK_DECOR_DOOR);

                        entries.accept(ModArchitecturalBlocks.DARK_DOOR_BLOCK);
                        entries.accept(ModArchitecturalBlocks.FORSET_DOOR_BLOCK);
                        entries.accept(ModArchitecturalBlocks.NIGHT_DOOR_BLOCK);
                        entries.accept(ModArchitecturalBlocks.SPIDER_DOOR_BLOCK);
                        entries.accept(ModArchitecturalBlocks.VAMPIRE_DOOR_BLOCK);

                        entries.accept(ModArchitecturalBlocks.DESERT_FORTRESS_DOOR_BLOCK);
                        entries.accept(ModArchitecturalBlocks.DESERT_TEMPLE_DOOR_BLOCK);
                        entries.accept(ModArchitecturalBlocks.DESERT_TOWN_DOOR_BLOCK);
                        entries.accept(ModArchitecturalBlocks.DESERT_WOVEN_DOOR_BLOCK);

                        /* Clock */
                        entries.accept(ModUtilityBlocks.CRIMSON_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.OCEANIC_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.WOODEN_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.OBSIDIAN_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.TIMBER_RING_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.BIRCH_ECO_CLOCK_BLOCK);

                        entries.accept(ModUtilityBlocks.CLASSIC_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.DARK_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.DAY_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.DESERT_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.FOREST_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.NIGHT_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.SPACE_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.SPIDER_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.VAMPIRE_WALL_CLOCK_BLOCK);
                        entries.accept(ModUtilityBlocks.VINTAGE_WALL_CLOCK_BLOCK);

                        /* Barometer */
                        entries.accept(ModUtilityBlocks.BAROMETER_BASE_BLOCK);
                        entries.accept(ModUtilityBlocks.BAROMETER_FROST_BLOCK);
                        entries.accept(ModUtilityBlocks.BAROMETER_THUNDERSTORM_BLOCK);

                        /* Trash Can */
                        entries.accept(ModUtilityBlocks.TRASH_BLOCK);
                        entries.accept(ModUtilityBlocks.DARK_TRASHCAN_BLOCK);
                        entries.accept(ModUtilityBlocks.SPIDER_TRASHCAN_BLOCK);
                        entries.accept(ModUtilityBlocks.VAMPIRE_TRASHCAN_BLOCK);

                        /* Craft Block */
                        entries.accept(ModUtilityBlocks.KEYBOX_BLOCK);
                     // entries.accept(ModUtilityBlocks.BATANIC_TABLE_BLOCK);
                    })
                    .build());

    public static void registerItemGroups() {
        // Метод для инициализации в главном классе
    }
}
