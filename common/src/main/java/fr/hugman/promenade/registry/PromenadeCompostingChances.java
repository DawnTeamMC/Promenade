package fr.hugman.promenade.registry;

import fr.hugman.promenade.block.PromenadeBlocks;
import fr.hugman.promenade.item.PromenadeItems;
import net.minecraft.world.level.ItemLike;

import java.util.function.BiConsumer;

public class PromenadeCompostingChances {
    /**
     * Gives the chance each of the mod's items has to add a layer to a composter.
     * Fabric registers them at runtime, while NeoForge reads them from a data map generated from this list.
     */
    public static void register(BiConsumer<ItemLike, Float> registrar) {
        registrar.accept(PromenadeBlocks.OAK_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.SPRUCE_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.BIRCH_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.JUNGLE_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.ACACIA_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.CHERRY_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.DARK_OAK_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.PALE_OAK_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.MANGROVE_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.AZALEA_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.FLOWERING_AZALEA_LEAF_PILE, 0.5F);

        registrar.accept(PromenadeBlocks.DANDELION_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.POPPY_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.BLUE_ORCHID_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.ALLIUM_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.AZURE_BLUET_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.RED_TULIP_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.ORANGE_TULIP_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.WHITE_TULIP_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.PINK_TULIP_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.OXEYE_DAISY_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.CORNFLOWER_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.LILY_OF_THE_VALLEY_PILE, 0.65F);
        registrar.accept(PromenadeBlocks.WITHER_ROSE_PILE, 0.65F);

        registrar.accept(PromenadeBlocks.SNOWY_OAK_LEAVES, 0.3f);
        registrar.accept(PromenadeBlocks.SNOWY_SPRUCE_LEAVES, 0.3f);
        registrar.accept(PromenadeBlocks.SNOWY_BIRCH_LEAVES, 0.3f);
        registrar.accept(PromenadeBlocks.SNOWY_JUNGLE_LEAVES, 0.3f);
        registrar.accept(PromenadeBlocks.SNOWY_ACACIA_LEAVES, 0.3f);
        registrar.accept(PromenadeBlocks.SNOWY_CHERRY_LEAVES, 0.3f);
        registrar.accept(PromenadeBlocks.SNOWY_DARK_OAK_LEAVES, 0.3f);
        registrar.accept(PromenadeBlocks.SNOWY_PALE_OAK_LEAVES, 0.3f);
        registrar.accept(PromenadeBlocks.SNOWY_MANGROVE_LEAVES, 0.3f);
        registrar.accept(PromenadeBlocks.SNOWY_AZALEA_LEAVES, 0.3f);
        registrar.accept(PromenadeBlocks.SNOWY_FLOWERING_AZALEA_LEAVES, 0.3f);

        registrar.accept(PromenadeBlocks.BLUSH_SAKURA_SAPLING, 0.3F);
        registrar.accept(PromenadeBlocks.BLUSH_SAKURA_BLOSSOMS, 0.3F);
        registrar.accept(PromenadeBlocks.SNOWY_BLUSH_SAKURA_BLOSSOMS, 0.3F);
        registrar.accept(PromenadeBlocks.BLUSH_SAKURA_BLOSSOM_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.COTTON_SAKURA_SAPLING, 0.3F);
        registrar.accept(PromenadeBlocks.COTTON_SAKURA_BLOSSOMS, 0.3F);
        registrar.accept(PromenadeBlocks.SNOWY_COTTON_SAKURA_BLOSSOMS, 0.3F);
        registrar.accept(PromenadeBlocks.COTTON_SAKURA_BLOSSOM_PILE, 0.3F);

        registrar.accept(PromenadeBlocks.SAP_MAPLE_SAPLING, 0.3F);
        registrar.accept(PromenadeBlocks.SAP_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.SNOWY_SAP_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.FALLEN_SAP_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.SAP_MAPLE_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.VERMILION_MAPLE_SAPLING, 0.3F);
        registrar.accept(PromenadeBlocks.VERMILION_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.SNOWY_VERMILION_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.FALLEN_VERMILION_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.VERMILION_MAPLE_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.FULVOUS_MAPLE_SAPLING, 0.3F);
        registrar.accept(PromenadeBlocks.FULVOUS_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.SNOWY_FULVOUS_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.FALLEN_FULVOUS_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.FULVOUS_MAPLE_LEAF_PILE, 0.3F);
        registrar.accept(PromenadeBlocks.MIKADO_MAPLE_SAPLING, 0.3F);
        registrar.accept(PromenadeBlocks.MIKADO_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.SNOWY_MIKADO_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.FALLEN_MIKADO_MAPLE_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.MIKADO_MAPLE_LEAF_PILE, 0.3F);

        registrar.accept(PromenadeBlocks.PALM_SAPLING, 0.3F);
        registrar.accept(PromenadeBlocks.PALM_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.SNOWY_PALM_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.PALM_HANGING_LEAVES, 0.3F);
        registrar.accept(PromenadeBlocks.PALM_LEAF_PILE, 0.3F);

        registrar.accept(PromenadeBlocks.DARK_AMARANTH_ROOTS, 0.65F);
        registrar.accept(PromenadeBlocks.DARK_AMARANTH_WART_BLOCK, 0.85F);
        registrar.accept(PromenadeBlocks.DARK_AMARANTH_FUNGUS, 0.65F);

        registrar.accept(PromenadeBlocks.SOUL_SHROOMLIGHT, 0.65F);

        registrar.accept(PromenadeBlocks.COILED_VINES, 0.5F);

        registrar.accept(PromenadeItems.BLUEBERRIES, 0.3F);

        registrar.accept(PromenadeItems.BANANA, 0.65F);
        registrar.accept(PromenadeItems.APRICOT, 0.65F);
        registrar.accept(PromenadeItems.MANGO, 0.65F);
    }
}
