package com.dweb.useful_interactive.registry.blocks;

import com.dweb.useful_interactive.block.door.DoorDecor;
import com.dweb.useful_interactive.block.window.HorizontalDecorativePaneBlock;
import com.dweb.useful_interactive.block.window.HorizontalPaneBlock;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;/* 
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoubleBlockCombiner.BlockType;
import net.minecraft.world.level.block.sounds.BlockSoundSet;*/
import net.minecraft.world.level.block.sounds.BlockSoundSets;
//import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;


/**
 * Registry class for decorative architectural components such as doors, glass panes, and trellises.
 * Configures distinct mechanical behaviors, transparency settings, and physical boundaries.
 */
@SuppressWarnings("null")
public class ModArchitecturalBlocks {

    // =========================================================================
    // RESOURCE KEYS
    // =========================================================================

    public static final ResourceKey<Block> OAK_DECOR_DOOR_KEY = ModBlocks.createBlockKey("oak_decor_door");
    public static final ResourceKey<Block> OAK_GLASS_DECOR_DOOR_KEY = ModBlocks.createBlockKey("oak_glass_decor_door");
    public static final ResourceKey<Block> METAL_DECOR_DOOR_KEY = ModBlocks.createBlockKey("metal_decor_door");
    public static final ResourceKey<Block> BIRCH_DECOR_DOOR_KEY = ModBlocks.createBlockKey("birch_decor_door");
    public static final ResourceKey<Block> GLASS_DECOR_DOOR_KEY = ModBlocks.createBlockKey("glass_decor_door");

    public static final ResourceKey<Block> DARK_DOOR_KEY = ModBlocks.createBlockKey("dark_door");
    public static final ResourceKey<Block> FOREST_DOOR_KEY = ModBlocks.createBlockKey("forest_door");
    public static final ResourceKey<Block> NIGHT_DOOR_KEY = ModBlocks.createBlockKey("night_door");
    public static final ResourceKey<Block> SPIDER_DOOR_KEY = ModBlocks.createBlockKey("spider_door");
    public static final ResourceKey<Block> VAMPIRE_DOOR_KEY = ModBlocks.createBlockKey("vampire_door");

        public static final ResourceKey<Block> DESERT_FORTRESS_DOOR_KEY = ModBlocks.createBlockKey("desert_fortress_door");
        public static final ResourceKey<Block> DESERT_TEMPLE_DOOR_KEY = ModBlocks.createBlockKey("desert_temple_door");
        public static final ResourceKey<Block> DESERT_TOWN_DOOR_KEY = ModBlocks.createBlockKey("desert_town_door");
        public static final ResourceKey<Block> DESERT_WOVEN_DOOR_KEY = ModBlocks.createBlockKey("desert_woven_door");

    public static final ResourceKey<Block> OAK_GLASS_PANE_KEY = ModBlocks.createBlockKey("oak_glass_pane");
    public static final ResourceKey<Block> OAK_IRON_GLASS_PANE_KEY = ModBlocks.createBlockKey("oak_iron_glass_pane");
    public static final ResourceKey<Block> IRON_GLASS_PANE_KEY = ModBlocks.createBlockKey("iron_glass_pane");
    public static final ResourceKey<Block> BIRCH_IRON_GLASS_PANE_KEY = ModBlocks.createBlockKey("birch_iron_glass_pane");

    public static final ResourceKey<Block> VAMPIRE_WINDOW_KEY = ModBlocks.createBlockKey("vampire_window");
    public static final ResourceKey<Block> DARK_WINDOW_KEY = ModBlocks.createBlockKey("dark_window");
    public static final ResourceKey<Block> SPIDER_WINDOW_1_KEY = ModBlocks.createBlockKey("spider_window1");
    public static final ResourceKey<Block> SPIDER_WINDOW_2_KEY = ModBlocks.createBlockKey("spider_window2");
        
    public static final ResourceKey<Block> DESERT_BAMBOO_GRATE_KEY = ModBlocks.createBlockKey("desert_bamboo_grate");
    public static final ResourceKey<Block> DESERT_COLORS_WINDOW_KEY = ModBlocks.createBlockKey("desert_colors_window");
    public static final ResourceKey<Block> DESERT_FRAMED_WINDOW_KEY = ModBlocks.createBlockKey("desert_framed_window");
    public static final ResourceKey<Block> DESERT_SANDSTONE_GRATE_KEY = ModBlocks.createBlockKey("desert_sandstone_grate");
    public static final ResourceKey<Block> DESERT_SHUTTERS_KEY = ModBlocks.createBlockKey("desert_shutters");
    public static final ResourceKey<Block> DESERT_TERRACOTTA_GRATE_KEY = ModBlocks.createBlockKey("desert_terracotta_grate");
    public static final ResourceKey<Block> DESERT_WOOD_LOUVER_KEY = ModBlocks.createBlockKey("desert_wood_louver");

    public static final ResourceKey<Block> BIRCH_GARDEN_TRELLIS_KEY = ModBlocks.createBlockKey("birch_garden_trellis");
    public static final ResourceKey<Block> BIRCH_DECORATIVE_STRIP_1_KEY = ModBlocks.createBlockKey("birch_decorative_strip_1");
    public static final ResourceKey<Block> BIRCH_DECORATIVE_STRIP_2_KEY = ModBlocks.createBlockKey("birch_decorative_strip_2");


    // =========================================================================
    // BLOCK INSTANCES
    // =========================================================================

    // --- Doors ---

    public static final Block OAK_DECOR_DOOR = ModBlocks.registerBlock(
            new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(OAK_DECOR_DOOR_KEY)), OAK_DECOR_DOOR_KEY
    );

    public static final Block OAK_GLASS_DECOR_DOOR = ModBlocks.registerBlock(
            new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(OAK_GLASS_DECOR_DOOR_KEY)), OAK_GLASS_DECOR_DOOR_KEY
    );

    public static final Block METAL_DECOR_DOOR = ModBlocks.registerBlock(
        new DoorDecor(
                BlockSetType./*OAK*/DEFAULT_WOOD, 
                BlockBehaviour.Properties.of() // BlockBehaviour.Properties.of()
                        .mapColor(MapColor.METAL)
                        .setId(METAL_DECOR_DOOR_KEY) //setId
                        .strength(2.0f)
                        .noOcclusion() // Двери имеют прозрачные части noOcclusion
        ),
        METAL_DECOR_DOOR_KEY
    );
    public static final Block BIRCH_DECOR_DOOR = ModBlocks.registerBlock(
            new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(BIRCH_DECOR_DOOR_KEY).mapColor(MapColor.SAND)), BIRCH_DECOR_DOOR_KEY
    );

    public static final Block GLASS_DECOR_DOOR = ModBlocks.registerBlock(
            new DoorDecor(BlockSetType./*BIRCH*/DEFAULT_WOOD, createWoodenDoorProps(GLASS_DECOR_DOOR_KEY).mapColor(MapColor.SAND)), GLASS_DECOR_DOOR_KEY
    );

    public static final Block DARK_DOOR_BLOCK = ModBlocks.registerBlock(
            new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(DARK_DOOR_KEY).mapColor(MapColor.SAND)), DARK_DOOR_KEY
    );
    public static final Block FORSET_DOOR_BLOCK = ModBlocks.registerBlock(
            new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(FOREST_DOOR_KEY).mapColor(MapColor.SAND)), FOREST_DOOR_KEY
    );
    public static final Block NIGHT_DOOR_BLOCK = ModBlocks.registerBlock(
            new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(NIGHT_DOOR_KEY).mapColor(MapColor.SAND)), NIGHT_DOOR_KEY
    );
    public static final Block SPIDER_DOOR_BLOCK = ModBlocks.registerBlock(
            new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(SPIDER_DOOR_KEY).mapColor(MapColor.SAND)), SPIDER_DOOR_KEY
    );
    public static final Block VAMPIRE_DOOR_BLOCK = ModBlocks.registerBlock(
            new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(VAMPIRE_DOOR_KEY).mapColor(MapColor.SAND)), VAMPIRE_DOOR_KEY
    );
    


        public static final Block DESERT_FORTRESS_DOOR_BLOCK = ModBlocks.registerBlock(
                new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(DESERT_FORTRESS_DOOR_KEY).mapColor(MapColor.SAND)), DESERT_FORTRESS_DOOR_KEY
        );
        public static final Block DESERT_TEMPLE_DOOR_BLOCK = ModBlocks.registerBlock(
                new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(DESERT_TEMPLE_DOOR_KEY).mapColor(MapColor.SAND)), DESERT_TEMPLE_DOOR_KEY
        );
        public static final Block DESERT_TOWN_DOOR_BLOCK = ModBlocks.registerBlock(
                new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(DESERT_TOWN_DOOR_KEY).mapColor(MapColor.SAND)), DESERT_TOWN_DOOR_KEY
        );
        public static final Block DESERT_WOVEN_DOOR_BLOCK = ModBlocks.registerBlock(
                new DoorDecor(BlockSetType.DEFAULT_WOOD, createWoodenDoorProps(DESERT_WOVEN_DOOR_KEY).mapColor(MapColor.SAND)), DESERT_WOVEN_DOOR_KEY
        );

    // --- Glass Panes ---

    public static final Block OAK_GLASS_PANE = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(OAK_GLASS_PANE_KEY)), OAK_GLASS_PANE_KEY
    );

    public static final Block OAK_IRON_GLASS_PANE = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(OAK_IRON_GLASS_PANE_KEY)), OAK_IRON_GLASS_PANE_KEY
    );

    public static final Block IRON_GLASS_PANE = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(IRON_GLASS_PANE_KEY)), IRON_GLASS_PANE_KEY
    );

    public static final Block BIRCH_IRON_GLASS_PANE = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(BIRCH_IRON_GLASS_PANE_KEY)), BIRCH_IRON_GLASS_PANE_KEY
    );



        public static final Block VAMPIRE_WINDOW = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(VAMPIRE_WINDOW_KEY)), VAMPIRE_WINDOW_KEY
        );

    public static final Block DARK_WINDOW = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(DARK_WINDOW_KEY)), DARK_WINDOW_KEY
    );

    public static final Block DESERT_BAMBOO_GRATE_BLOCK = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(DESERT_BAMBOO_GRATE_KEY)), DESERT_BAMBOO_GRATE_KEY
    );
    public static final Block DESERT_COLORS_WINDOW_BLOCK = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(DESERT_COLORS_WINDOW_KEY)), DESERT_COLORS_WINDOW_KEY
    );
    public static final Block DESERT_FRAMED_WINDOW_BLOCK = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(DESERT_FRAMED_WINDOW_KEY)), DESERT_FRAMED_WINDOW_KEY
    );
    public static final Block DESERT_SHUTTERS_BLOCK = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(DESERT_SHUTTERS_KEY)), DESERT_SHUTTERS_KEY
    );
    public static final Block DESERT_SANDSTONE_GRATE_BLOCK = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(DESERT_SANDSTONE_GRATE_KEY)), DESERT_SANDSTONE_GRATE_KEY
    );
    public static final Block DESERT_WOOD_LOUVER_BLOCK = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(DESERT_WOOD_LOUVER_KEY)), DESERT_WOOD_LOUVER_KEY
    );
    public static final Block DESERT_TERRACOTTA_GRATE_BLOCK = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(DESERT_TERRACOTTA_GRATE_KEY)), DESERT_TERRACOTTA_GRATE_KEY
    );
    


    public static final Block SPIDER_WINDOW_1 = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(SPIDER_WINDOW_1_KEY)), SPIDER_WINDOW_1_KEY
    );

    public static final Block SPIDER_WINDOW_2 = ModBlocks.registerBlock(
            new HorizontalPaneBlock(createGlassPaneProps(SPIDER_WINDOW_2_KEY)), SPIDER_WINDOW_2_KEY
    );

    // --- Decorative Strips & Trellises ---

    public static final Block BIRCH_GARDEN_TRELLIS_BLOCK = ModBlocks.registerBlock(
            new HorizontalDecorativePaneBlock(createWoodenPaneProps(BIRCH_GARDEN_TRELLIS_KEY)), BIRCH_GARDEN_TRELLIS_KEY
    );

    public static final Block BIRCH_DECORATIVE_STRIP_1_BLOCK = ModBlocks.registerBlock(
            new HorizontalDecorativePaneBlock(createWoodenPaneProps(BIRCH_DECORATIVE_STRIP_1_KEY)), BIRCH_DECORATIVE_STRIP_1_KEY
    );

    public static final Block BIRCH_DECORATIVE_STRIP_2_BLOCK = ModBlocks.registerBlock(
            new HorizontalDecorativePaneBlock(createWoodenPaneProps(BIRCH_DECORATIVE_STRIP_2_KEY)), BIRCH_DECORATIVE_STRIP_2_KEY
    );

    // =========================================================================
    // PROPERTY FACTORIES
    // =========================================================================


    private static BlockBehaviour.Properties createWoodenDoorProps(ResourceKey<Block> key) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOD)
                .setId(key)
                .strength(1.5f)
                .sound(BlockSoundSets.WOOD)
                .noOcclusion();
    }

    private static BlockBehaviour.Properties createGlassPaneProps(ResourceKey<Block> key) {
        return BlockBehaviour.Properties.of()
                .setId(key)
                .noOcclusion()
                .strength(2.0f)
    .sound(/*SoundType.GLASS*/BlockSoundSets.GLASS);
    }

    private static BlockBehaviour.Properties createWoodenPaneProps(ResourceKey<Block> key) {
        return BlockBehaviour.Properties.of()
                .setId(key)
                .noOcclusion()
                .strength(2.0f)
                .sound(BlockSoundSets.WOOD);
    }

    public static void register() {}
}
